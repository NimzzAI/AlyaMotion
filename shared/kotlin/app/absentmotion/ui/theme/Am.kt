package app.absentmotion.ui.theme

import androidx.compose.runtime.getValue
import app.absentmotion.globalState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

data class Palette(
    val TopBar: Color,
    val PreviewBg: Color,
    val TimelineBg: Color,
    val Panel: Color,
    val PanelInset: Color,
    val Button: Color,
    val Field: Color,
    val FieldHi: Color,
    val Chosen: Color,
    val Well: Color,
    val Deepest: Color,
    val Line: Color,
    val MenuLine: Color,
    val KeyDigit: Color,
    val KeySymbol: Color,
    val Scrim: Color,
    val PressEditor: Color,
    val OnDark: Color,
    val OnDarkDim: Color,
    val Caption: Color,
    val Faint: Color,
    val Inactive: Color,
    val OnScrim: Color,
    val Accent: Color,
    val AccentLit: Color,
    val AccentGlow: Color,
    val AccentDeep: Color,
    val OnAccent: Color,
    val Cool: Color,
    val CoolDeep: Color,
    val Gold: Color,
    val Favorite: Color,
    val Warning: Color,
    val Bookmark: Color,
    val LayerBar: Color,
    val LayerBarStripe: Color,
    val TextBar: Color,
    val TextBarStripe: Color,
    val AudioBar: Color,
    val AudioWave: Color,
    val OnBar: Color,
    val OnAudioBar: Color,
    val HomeBg: Color,
    val Card: Color,
    val SheetBg: Color,
    val Navy: Color,
    val HomeAccent: Color,
    val OnNavy: Color,
    val OnNavyAccent: Color,
    val NavyHi: Color,
    val NavyLine: Color,
    val HomeInk: Color,
    val HomeMid: Color,
    val HomeDim: Color,
    val HomeFaint: Color,
    val HomeLine: Color,
    val HomePanel: Color,
    val HomeDrawer: Color,
    val SwitchOff: Color,
    val Thumb: Color,
    val MenuScrim: Color,
    val PressHome: Color,
    val SelectionBorder: Color? = null,
    val SelectionHandle: Color? = null,
) {
    fun toMap(): Map<String, Color> = linkedMapOf(
        "TopBar" to TopBar,
        "PreviewBg" to PreviewBg,
        "TimelineBg" to TimelineBg,
        "Panel" to Panel,
        "PanelInset" to PanelInset,
        "Button" to Button,
        "Field" to Field,
        "FieldHi" to FieldHi,
        "Chosen" to Chosen,
        "Well" to Well,
        "Deepest" to Deepest,
        "Line" to Line,
        "MenuLine" to MenuLine,
        "KeyDigit" to KeyDigit,
        "KeySymbol" to KeySymbol,
        "Scrim" to Scrim,
        "PressEditor" to PressEditor,
        "OnDark" to OnDark,
        "OnDarkDim" to OnDarkDim,
        "Caption" to Caption,
        "Faint" to Faint,
        "Inactive" to Inactive,
        "OnScrim" to OnScrim,
        "Accent" to Accent,
        "AccentLit" to AccentLit,
        "AccentGlow" to AccentGlow,
        "AccentDeep" to AccentDeep,
        "OnAccent" to OnAccent,
        "Cool" to Cool,
        "CoolDeep" to CoolDeep,
        "Gold" to Gold,
        "Favorite" to Favorite,
        "Warning" to Warning,
        "Bookmark" to Bookmark,
        "LayerBar" to LayerBar,
        "LayerBarStripe" to LayerBarStripe,
        "TextBar" to TextBar,
        "TextBarStripe" to TextBarStripe,
        "AudioBar" to AudioBar,
        "AudioWave" to AudioWave,
        "OnBar" to OnBar,
        "OnAudioBar" to OnAudioBar,
        "HomeBg" to HomeBg,
        "Card" to Card,
        "SheetBg" to SheetBg,
        "Navy" to Navy,
        "HomeAccent" to HomeAccent,
        "OnNavy" to OnNavy,
        "OnNavyAccent" to OnNavyAccent,
        "NavyHi" to NavyHi,
        "NavyLine" to NavyLine,
        "HomeInk" to HomeInk,
        "HomeMid" to HomeMid,
        "HomeDim" to HomeDim,
        "HomeFaint" to HomeFaint,
        "HomeLine" to HomeLine,
        "HomePanel" to HomePanel,
        "HomeDrawer" to HomeDrawer,
        "SwitchOff" to SwitchOff,
        "Thumb" to Thumb,
        "MenuScrim" to MenuScrim,
        "PressHome" to PressHome,
        "SelectionBorder" to (SelectionBorder ?: Accent),
        "SelectionHandle" to (SelectionHandle ?: OnDark),
    )

    companion object {
        val Names: List<String> = listOf(
            "TopBar",
            "PreviewBg",
            "TimelineBg",
            "Panel",
            "PanelInset",
            "Button",
            "Field",
            "FieldHi",
            "Chosen",
            "Well",
            "Deepest",
            "Line",
            "MenuLine",
            "KeyDigit",
            "KeySymbol",
            "Scrim",
            "PressEditor",
            "OnDark",
            "OnDarkDim",
            "Caption",
            "Faint",
            "Inactive",
            "OnScrim",
            "Accent",
            "AccentLit",
            "AccentGlow",
            "AccentDeep",
            "OnAccent",
            "Cool",
            "CoolDeep",
            "Gold",
            "Favorite",
            "Warning",
            "Bookmark",
            "LayerBar",
            "LayerBarStripe",
            "TextBar",
            "TextBarStripe",
            "AudioBar",
            "AudioWave",
            "OnBar",
            "OnAudioBar",
            "HomeBg",
            "Card",
            "SheetBg",
            "Navy",
            "HomeAccent",
            "OnNavy",
            "OnNavyAccent",
            "NavyHi",
            "NavyLine",
            "HomeInk",
            "HomeMid",
            "HomeDim",
            "HomeFaint",
            "HomeLine",
            "HomePanel",
            "HomeDrawer",
            "SwitchOff",
            "Thumb",
            "MenuScrim",
            "PressHome",
            "SelectionBorder",
            "SelectionHandle",
        )

        fun from(colours: Map<String, Color>, base: Palette = AlyaMotion): Palette = Palette(
            TopBar = colours["TopBar"] ?: base.TopBar,
            PreviewBg = colours["PreviewBg"] ?: base.PreviewBg,
            TimelineBg = colours["TimelineBg"] ?: base.TimelineBg,
            Panel = colours["Panel"] ?: base.Panel,
            PanelInset = colours["PanelInset"] ?: base.PanelInset,
            Button = colours["Button"] ?: base.Button,
            Field = colours["Field"] ?: base.Field,
            FieldHi = colours["FieldHi"] ?: base.FieldHi,
            Chosen = colours["Chosen"] ?: base.Chosen,
            Well = colours["Well"] ?: base.Well,
            Deepest = colours["Deepest"] ?: base.Deepest,
            Line = colours["Line"] ?: base.Line,
            MenuLine = colours["MenuLine"] ?: base.MenuLine,
            KeyDigit = colours["KeyDigit"] ?: base.KeyDigit,
            KeySymbol = colours["KeySymbol"] ?: base.KeySymbol,
            Scrim = colours["Scrim"] ?: base.Scrim,
            PressEditor = colours["PressEditor"] ?: base.PressEditor,
            OnDark = colours["OnDark"] ?: base.OnDark,
            OnDarkDim = colours["OnDarkDim"] ?: base.OnDarkDim,
            Caption = colours["Caption"] ?: base.Caption,
            Faint = colours["Faint"] ?: base.Faint,
            Inactive = colours["Inactive"] ?: base.Inactive,
            OnScrim = colours["OnScrim"] ?: base.OnScrim,
            Accent = colours["Accent"] ?: base.Accent,
            AccentLit = colours["AccentLit"] ?: base.AccentLit,
            AccentGlow = colours["AccentGlow"] ?: base.AccentGlow,
            AccentDeep = colours["AccentDeep"] ?: base.AccentDeep,
            OnAccent = colours["OnAccent"] ?: base.OnAccent,
            Cool = colours["Cool"] ?: base.Cool,
            CoolDeep = colours["CoolDeep"] ?: base.CoolDeep,
            Gold = colours["Gold"] ?: base.Gold,
            Favorite = colours["Favorite"] ?: colours["Gold"] ?: base.Favorite,
            Warning = colours["Warning"] ?: base.Warning,
            Bookmark = colours["Bookmark"] ?: base.Bookmark,
            LayerBar = colours["LayerBar"] ?: base.LayerBar,
            LayerBarStripe = colours["LayerBarStripe"] ?: base.LayerBarStripe,
            TextBar = colours["TextBar"] ?: base.TextBar,
            TextBarStripe = colours["TextBarStripe"] ?: base.TextBarStripe,
            AudioBar = colours["AudioBar"] ?: base.AudioBar,
            AudioWave = colours["AudioWave"] ?: base.AudioWave,
            OnBar = colours["OnBar"] ?: base.OnBar,
            OnAudioBar = colours["OnAudioBar"] ?: base.OnAudioBar,
            HomeBg = colours["HomeBg"] ?: base.HomeBg,
            Card = colours["Card"] ?: base.Card,
            SheetBg = colours["SheetBg"] ?: base.SheetBg,
            Navy = colours["Navy"] ?: base.Navy,
            HomeAccent = colours["HomeAccent"] ?: base.HomeAccent,
            OnNavy = colours["OnNavy"] ?: base.OnNavy,
            OnNavyAccent = colours["OnNavyAccent"] ?: base.OnNavyAccent,
            NavyHi = colours["NavyHi"] ?: base.NavyHi,
            NavyLine = colours["NavyLine"] ?: base.NavyLine,
            HomeInk = colours["HomeInk"] ?: base.HomeInk,
            HomeMid = colours["HomeMid"] ?: base.HomeMid,
            HomeDim = colours["HomeDim"] ?: base.HomeDim,
            HomeFaint = colours["HomeFaint"] ?: base.HomeFaint,
            HomeLine = colours["HomeLine"] ?: base.HomeLine,
            HomePanel = colours["HomePanel"] ?: base.HomePanel,
            HomeDrawer = colours["HomeDrawer"] ?: base.HomeDrawer,
            SwitchOff = colours["SwitchOff"] ?: base.SwitchOff,
            Thumb = colours["Thumb"] ?: base.Thumb,
            MenuScrim = colours["MenuScrim"] ?: base.MenuScrim,
            PressHome = colours["PressHome"] ?: base.PressHome,
            SelectionBorder = colours["SelectionBorder"]?.takeIf { it != (colours["Accent"] ?: base.Accent) },
            SelectionHandle = colours["SelectionHandle"]?.takeIf { it != (colours["OnDark"] ?: base.OnDark) },
        )

        val AlyaMotion = Palette(
            TopBar = Color(0xFFFFFFFF),
            PreviewBg = Color(0xFFE3F1FA),
            TimelineBg = Color(0xFFF0F8FD),
            Panel = Color(0xFFFAFDFF),
            PanelInset = Color(0xFFEDF7FC),
            Button = Color(0xFFE4F2FA),
            Field = Color(0xFFF2F9FD),
            FieldHi = Color(0xFFE2F1FA),
            Chosen = Color(0xFFCCE9F8),
            Well = Color(0xFFE7F3FA),
            Deepest = Color(0xFFD1E5F2),
            Line = Color(0xFFD7E8F4),
            MenuLine = Color(0xFFE4F1FA),
            KeyDigit = Color(0xFFEBF5FC),
            KeySymbol = Color(0xFFDDEEF9),
            Scrim = Color(0xCC0F2438),
            PressEditor = Color(0x140284C7),
            OnDark = Color(0xFF102436),
            OnDarkDim = Color(0xFF526D85),
            Caption = Color(0xFF425D75),
            Faint = Color(0xFF7B95AB),
            Inactive = Color(0xFFA8C0D4),
            OnScrim = Color(0xFFFFFFFF),
            Accent = Color(0xFF0284C7),
            AccentLit = Color(0xFF38BDF8),
            AccentGlow = Color(0xFF7DD3FC),
            AccentDeep = Color(0xFFBAE6FD),
            OnAccent = Color(0xFFFFFFFF),
            Cool = Color(0xFF0EA5E9),
            CoolDeep = Color(0xFFBAE6FD),
            Gold = Color(0xFFC2820A),
            Favorite = Color(0xFFD98B0A),
            Warning = Color(0xFFC83746),
            Bookmark = Color(0xFF2563EB),
            LayerBar = Color(0xFF38BDF8),
            LayerBarStripe = Color(0xFF22B1F0),
            TextBar = Color(0xFF7DD3FC),
            TextBarStripe = Color(0xFF64C8FA),
            AudioBar = Color(0xFF5E81AC),
            AudioWave = Color(0xFFE0F2FE),
            OnBar = Color(0xFF0F2438),
            OnAudioBar = Color(0xFFFFFFFF),
            HomeBg = Color(0xFFF4FAFD),
            Card = Color(0xFFFFFFFF),
            SheetBg = Color(0xFFEAF6FC),
            Navy = Color(0xFF14314A),
            HomeAccent = Color(0xFF0284C7),
            OnNavy = Color(0xFFFFFFFF),
            OnNavyAccent = Color(0xFF7DD3FC),
            NavyHi = Color(0xFF214A6E),
            NavyLine = Color(0xFF1D405E),
            HomeInk = Color(0xFF102436),
            HomeMid = Color(0xFF4F6B82),
            HomeDim = Color(0xFF637E94),
            HomeFaint = Color(0xFF9CB4C7),
            HomeLine = Color(0xFFD6E8F4),
            HomePanel = Color(0xFFE6F4FC),
            HomeDrawer = Color(0xFFFAFDFF),
            SwitchOff = Color(0xFFB3CCE0),
            Thumb = Color(0xFFFFFFFF),
            MenuScrim = Color(0xCCF4FAFD),
            PressHome = Color(0x140284C7),
        )

        val AbsentMotion = AlyaMotion

        val Dark = Palette(
            TopBar = Color(0xFF132230),
            PreviewBg = Color(0xFF0C1620),
            TimelineBg = Color(0xFF101D29),
            Panel = Color(0xFF162737),
            PanelInset = Color(0xFF1B2F42),
            Button = Color(0xFF21384E),
            Field = Color(0xFF243D54),
            FieldHi = Color(0xFF2D4B66),
            Chosen = Color(0xFF355978),
            Well = Color(0xFF0E1A25),
            Deepest = Color(0xFF081018),
            Line = Color(0xFF22394D),
            MenuLine = Color(0xFF1E3346),
            KeyDigit = Color(0xFF2D4860),
            KeySymbol = Color(0xFF1E3448),
            Scrim = Color(0xE608111A),
            PressEditor = Color(0x1C7DD3FC),
            OnDark = Color(0xFFF0F8FF),
            OnDarkDim = Color(0xFF9CB8CF),
            Caption = Color(0xFFB8CFE0),
            Faint = Color(0xFF7A97B0),
            Inactive = Color(0xFF4D6880),
            OnScrim = Color(0xFFFFFFFF),
            Accent = Color(0xFF38BDF8),
            AccentLit = Color(0xFF7DD3FC),
            AccentGlow = Color(0xFFBAE6FD),
            AccentDeep = Color(0xFF174566),
            OnAccent = Color(0xFF0C1A26),
            Cool = Color(0xFF7DD3FC),
            CoolDeep = Color(0xFF1A4363),
            Gold = Color(0xFFFCD34D),
            Favorite = Color(0xFFFCD34D),
            Warning = Color(0xFFFCA5A5),
            Bookmark = Color(0xFF93C5FD),
            LayerBar = Color(0xFF38BDF8),
            LayerBarStripe = Color(0xFF29B1EE),
            TextBar = Color(0xFF7DD3FC),
            TextBarStripe = Color(0xFF65C7F8),
            AudioBar = Color(0xFF5E81AC),
            AudioWave = Color(0xFFE0F2FE),
            OnBar = Color(0xFF0B1824),
            OnAudioBar = Color(0xFFFFFFFF),
            HomeBg = Color(0xFF0E1924),
            Card = Color(0xFF152534),
            SheetBg = Color(0xFF12202E),
            Navy = Color(0xFFF0F8FF),
            HomeAccent = Color(0xFF38BDF8),
            OnNavy = Color(0xFF0E1924),
            OnNavyAccent = Color(0xFF0369A1),
            NavyHi = Color(0xFFD6E9F7),
            NavyLine = Color(0xFFBDD8EC),
            HomeInk = Color(0xFFF0F8FF),
            HomeMid = Color(0xFFA7C1D6),
            HomeDim = Color(0xFF8CA9C2),
            HomeFaint = Color(0xFF557087),
            HomeLine = Color(0xFF21364A),
            HomePanel = Color(0xFF1A2D3F),
            HomeDrawer = Color(0xFF12202D),
            SwitchOff = Color(0xFF3E5870),
            Thumb = Color(0xFF243B50),
            MenuScrim = Color(0xCC0E1924),
            PressHome = Color(0x187DD3FC),
        )

        val Daylight = AlyaMotion.copy(
            TopBar = Color(0xFFFFFFFF),
            PreviewBg = Color(0xFFEDF7FC),
            TimelineBg = Color(0xFFF5FAFD),
            Panel = Color(0xFFFFFFFF),
            PanelInset = Color(0xFFF2F9FD),
            Button = Color(0xFFEAF5FC),
            Field = Color(0xFFF6FBFE),
            FieldHi = Color(0xFFE9F4FB),
            Chosen = Color(0xFFD5EEFA),
            Well = Color(0xFFEDF6FC),
            Deepest = Color(0xFFDAEBF5),
            Line = Color(0xFFDCEBF5),
            MenuLine = Color(0xFFEAF4FB),
            HomeBg = Color(0xFFF9FCFE),
            Card = Color(0xFFFFFFFF),
            SheetBg = Color(0xFFF0F8FD),
            HomePanel = Color(0xFFEDF6FC),
            HomeDrawer = Color(0xFFFFFFFF),
            MenuScrim = Color(0xCCF9FCFE),
        )

        val LightGreen = AlyaMotion.copy(
            Accent = Color(0xFF0E7490),
            AccentLit = Color(0xFF22B8CF),
            AccentGlow = Color(0xFF67E8F9),
            AccentDeep = Color(0xFFCFFAFE),
            HomeAccent = Color(0xFF0E7490),
            OnNavyAccent = Color(0xFF67E8F9),
            LayerBar = Color(0xFF22B8CF),
            LayerBarStripe = Color(0xFF15AABF),
        )

        val BuiltIn: List<Pair<String, Palette>> = listOf("AlyaMotion" to AlyaMotion, "Dark" to Dark, "Daylight" to Daylight, "LightGreen" to LightGreen)

        val BuiltInDevices: Map<String, Map<String, Map<String, Color>>> = emptyMap()
    }
}

object Am {
    var palette: Palette by globalState { mutableStateOf(Palette.AlyaMotion) }

    val editorIsLight: Boolean get() = palette.TopBar.luminance() > 0.5f
    val homeIsLight: Boolean get() = palette.HomeBg.luminance() > 0.5f
    val OnScrimAccent: Color get() = if (homeIsLight) palette.OnNavyAccent else palette.HomeAccent
    private val navyIsLight: Boolean get() = palette.Navy.luminance() > 0.5f
    val DoneBg: Color get() = if (navyIsLight) palette.HomeBg else palette.Navy
    val OnDone: Color get() = if (navyIsLight) palette.HomeInk else palette.OnNavy
    val OnDoneAccent: Color get() = if (navyIsLight) palette.HomeAccent else palette.OnNavyAccent
    val DoneButton: Color get() = if (navyIsLight) palette.Card else palette.NavyHi

    val TopBar: Color get() = palette.TopBar
    val PreviewBg: Color get() = palette.PreviewBg
    val TimelineBg: Color get() = palette.TimelineBg
    val Panel: Color get() = palette.Panel
    val PanelInset: Color get() = palette.PanelInset
    val Button: Color get() = palette.Button
    val Field: Color get() = palette.Field
    val FieldHi: Color get() = palette.FieldHi
    val CardHeader: Color get() = palette.FieldHi
    val Chosen: Color get() = palette.Chosen
    val Well: Color get() = palette.Well
    val Deepest: Color get() = palette.Deepest
    val Line: Color get() = palette.Line
    val MenuLine: Color get() = palette.MenuLine
    val KeyDigit: Color get() = palette.KeyDigit
    val KeySymbol: Color get() = palette.KeySymbol
    val Scrim: Color get() = palette.Scrim
    val PressEditor: Color get() = palette.PressEditor

    val OnDark: Color get() = palette.OnDark
    val OnDarkDim: Color get() = palette.OnDarkDim
    val Caption: Color get() = palette.Caption
    val Faint: Color get() = palette.Faint
    val Inactive: Color get() = palette.Inactive
    val OnScrim: Color get() = palette.OnScrim

    val Accent: Color get() = palette.Accent
    val AccentLit: Color get() = palette.AccentLit
    val AccentGlow: Color get() = palette.AccentGlow
    val AccentDeep: Color get() = palette.AccentDeep
    val OnAccent: Color get() = palette.OnAccent

    val Cool: Color get() = palette.Cool
    val CoolDeep: Color get() = palette.CoolDeep
    val Gold: Color get() = palette.Gold
    val Favorite: Color get() = palette.Favorite
    val Warning: Color get() = palette.Warning
    val Bookmark: Color get() = palette.Bookmark
    val LayerBar: Color get() = palette.LayerBar
    val LayerBarStripe: Color get() = palette.LayerBarStripe
    val TextBar: Color get() = palette.TextBar
    val TextBarStripe: Color get() = palette.TextBarStripe
    val AudioBar: Color get() = palette.AudioBar
    val AudioWave: Color get() = palette.AudioWave
    val OnBar: Color get() = palette.OnBar
    val OnAudioBar: Color get() = palette.OnAudioBar

    val HomeBg: Color get() = palette.HomeBg
    val Card: Color get() = palette.Card
    val SheetBg: Color get() = palette.SheetBg
    val Navy: Color get() = palette.Navy
    val HomeAccent: Color get() = palette.HomeAccent
    val OnNavy: Color get() = palette.OnNavy
    val OnNavyAccent: Color get() = palette.OnNavyAccent
    val NavyHi: Color get() = palette.NavyHi
    val NavyLine: Color get() = palette.NavyLine
    val HomeInk: Color get() = palette.HomeInk
    val HomeMid: Color get() = palette.HomeMid
    val HomeDim: Color get() = palette.HomeDim
    val HomeFaint: Color get() = palette.HomeFaint
    val HomeLine: Color get() = palette.HomeLine
    val HomePanel: Color get() = palette.HomePanel
    val HomeDrawer: Color get() = palette.HomeDrawer
    val SwitchOff: Color get() = palette.SwitchOff
    val Thumb: Color get() = palette.Thumb
    val MenuScrim: Color get() = palette.MenuScrim
    val PressHome: Color get() = palette.PressHome
    val SelectionBorder: Color get() = palette.SelectionBorder ?: palette.Accent
    val SelectionHandle: Color get() = palette.SelectionHandle ?: palette.OnDark
}
