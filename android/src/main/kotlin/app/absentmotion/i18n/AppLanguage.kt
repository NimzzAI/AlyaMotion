package app.absentmotion.i18n

import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import androidx.annotation.RequiresApi
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import app.absentmotion.globalState

enum class AppLanguage(val tag: String, val nativeName: String) {
    Indonesian("id", "Bahasa Indonesia"),
    English("en", "English"),
    Javanese("jv", "Basa Jawa"),
    Sundanese("su", "Basa Sunda"),
    Hindi("hi", "हिन्दी"),
    Portuguese("pt-BR", "Português (Brasil)"),
    Spanish("es", "Español (Latinoamérica)"),
    SpanishSpain("es-ES", "Español (España)"),
    Filipino("fil", "Filipino"),
    Vietnamese("vi", "Tiếng Việt"),
    Thai("th", "ไทย"),
    Malay("ms", "Bahasa Melayu"),
    Arabic("ar", "العربية"),
    Persian("fa", "فارسی"),
    Urdu("ur", "اردو"),
    Turkish("tr", "Türkçe"),
    Russian("ru", "Русский"),
    Bengali("bn", "বাংলা"),
    Japanese("ja", "日本語"),
    Korean("ko", "한국어"),
    ChineseTraditional("zh-TW", "繁體中文"),
    ChineseSimplified("zh-CN", "简体中文"),
    French("fr", "Français"),
    German("de", "Deutsch"),
    Italian("it", "Italiano"),
    Polish("pl", "Polski"),
    Dutch("nl", "Nederlands"),
    Ukrainian("uk", "Українська");

    val language: String get() = tag.substringBefore('-')
    val region: String? get() = tag.substringAfter('-', "").ifEmpty { null }
    val rtl: Boolean get() = language in setOf("ar", "fa", "ur")

    companion object {
        val DEFAULT: AppLanguage = Indonesian
        val Featured: List<AppLanguage> = listOf(Indonesian, English, Javanese, Sundanese)

        fun match(tags: List<String>): AppLanguage? = tags.firstNotNullOfOrNull { tag ->
            val parts = tag.trim().replace('_', '-').split('-')
            val language = canonical(parts[0].lowercase())
            val region = parts.drop(1).firstOrNull { it.length == 2 && it.all(Char::isLetter) }?.uppercase()
                .let { if (language == "zh") chineseRegion(parts.drop(1).firstOrNull { it.length == 4 }, it) else it }
            entries.firstOrNull { it.language == language && it.region != null && it.region == region }
                ?: entries.firstOrNull { it.language == language && it.region == null }
                ?: entries.firstOrNull { it.language == language }
        }

        fun preselect(phoneTags: List<String>): AppLanguage = match(phoneTags) ?: DEFAULT

        fun suggestedOrder(top: AppLanguage): List<AppLanguage> = listOf(top) + entries.filter { it != top }

        fun fallbackTags(language: AppLanguage): String = when (language) {
            Indonesian -> "id,en"
            English -> "en,id"
            else -> "${language.tag},id,en"
        }

        private fun chineseRegion(script: String?, region: String?) =
            if (script?.lowercase() == "hant" || (script == null && region in setOf("TW", "HK", "MO"))) "TW" else "CN"

        private fun canonical(language: String) = when (language) {
            "in" -> "id"
            "jw" -> "jv"
            "tl" -> "fil"
            "zsm" -> "ms"
            "pes", "prs" -> "fa"
            else -> language
        }
    }
}

internal object AppLanguageState {
    var active: AppLanguage? by globalState { mutableStateOf(null) }
}

private fun LocaleList.tags() = (0 until size()).map { get(it).toLanguageTag() }

@RequiresApi(33)
private fun Context.locales() = getSystemService(LocaleManager::class.java)

private fun Context.chosen() = getSharedPreferences("language", Context.MODE_PRIVATE)

fun phoneLanguage(context: Context): AppLanguage = AppLanguage.DEFAULT

fun currentLanguage(context: Context): AppLanguage =
    AppLanguageState.active
        ?: AppLanguage.match(chosenTags(if (Build.VERSION.SDK_INT >= 33) context.locales().applicationLocales.tags() else null, context.chosen().getString("tag", null)))
        ?: AppLanguage.DEFAULT

internal fun chosenTags(appLocales: List<String>?, legacy: String?): List<String> = appLocales?.ifEmpty { null } ?: listOfNotNull(legacy)

internal fun legacyToMove(appLocales: List<String>, legacy: String?): String? = legacy?.takeIf { appLocales.isEmpty() }

fun keepLegacyLanguage(context: Context) {
    val saved = context.chosen().getString("tag", null)
    if (Build.VERSION.SDK_INT >= 33) {
        val manager = context.locales()
        if (saved != null) {
            legacyToMove(manager.applicationLocales.tags(), saved)?.let { tag ->
                val lang = AppLanguage.match(listOf(tag)) ?: AppLanguage.DEFAULT
                manager.applicationLocales = LocaleList.forLanguageTags(AppLanguage.fallbackTags(lang))
            }
        } else if (manager.applicationLocales.isEmpty) {
            manager.applicationLocales = LocaleList.forLanguageTags(AppLanguage.fallbackTags(AppLanguage.DEFAULT))
            context.chosen().edit().putString("tag", AppLanguage.DEFAULT.tag).apply()
        }
    } else if (saved == null) {
        context.chosen().edit().putString("tag", AppLanguage.DEFAULT.tag).apply()
    }
    AppLanguageState.active = currentLanguage(context)
}

fun applyLanguage(context: Context, language: AppLanguage) {
    context.chosen().edit().putString("tag", language.tag).commit()
    AppLanguageState.active = language
    if (Build.VERSION.SDK_INT >= 33) {
        runCatching { context.locales().applicationLocales = LocaleList.forLanguageTags(AppLanguage.fallbackTags(language)) }
    }
    AppText.install(context.localizedContext(language))
}

fun Context.localizedContext(language: AppLanguage): Context {
    val config = Configuration(resources.configuration)
    val list = LocaleList.forLanguageTags(AppLanguage.fallbackTags(language))
    config.setLocales(list)
    config.setLayoutDirection(list[0])
    return createConfigurationContext(config)
}

fun Context.inAppLanguage(): Context {
    val saved = chosen().getString("tag", null)
    val language = AppLanguageState.active
        ?: AppLanguage.match(listOfNotNull(saved))
        ?: AppLanguage.DEFAULT
    return localizedContext(language)
}

@Composable
fun LocalizedAppHost(content: @Composable () -> Unit) {
    val base = LocalContext.current
    val language = AppLanguageState.active ?: remember(base) { currentLanguage(base) }
    val localized = remember(base, language) { base.localizedContext(language) }
    val config = remember(localized) { localized.resources.configuration }
    val dir = if (language.rtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(
        LocalContext provides localized,
        LocalConfiguration provides config,
        LocalLayoutDirection provides dir,
        content = content,
    )
}

@Composable
fun Ltr(content: @Composable () -> Unit) = CompositionLocalProvider(
    LocalLayoutDirection provides LayoutDirection.Ltr,
    LocalTextStyle provides LocalTextStyle.current.copy(textAlign = TextAlign.Left, textDirection = TextDirection.Content),
    content = content,
)
