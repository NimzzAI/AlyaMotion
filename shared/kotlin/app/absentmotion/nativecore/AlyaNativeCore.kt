package app.absentmotion.nativecore

object AlyaNativeCore {
    private val loaded: Boolean by lazy {
        runCatching {
            System.loadLibrary("alyamotion_core")
            nativeVersion() > 0
        }.getOrDefault(false)
    }

    val available: Boolean get() = loaded

    fun extractPalette(argb: IntArray, limit: Int, reduced: Int): List<Int>? {
        if (!loaded || argb.isEmpty() || limit <= 0 || reduced <= 0) return null
        val out = runCatching { nativeExtractPalette(argb, limit, reduced) }.getOrNull() ?: return null
        return List(out.size) { out[it] }
    }

    fun buildPeakLod(data: ByteArray, factor: Int): ByteArray? {
        if (!loaded || data.isEmpty() || factor <= 0) return null
        return runCatching { nativeBuildPeakLod(data, factor) }.getOrNull()
    }

    fun reducePcmPeaks(pcm: ShortArray, channels: Int, samplesPerBin: Int): ByteArray? {
        if (!loaded || pcm.isEmpty() || channels <= 0 || samplesPerBin <= 0) return null
        return runCatching { nativeReducePcmPeaks(pcm, channels, samplesPerBin) }.getOrNull()
    }

    fun fftMagnitudeHann(frame: DoubleArray): DoubleArray? {
        if (!loaded || frame.size < 2) return null
        return runCatching { nativeFftMagnitudeHann(frame) }.getOrNull()
    }

    fun fftInPlace(real: DoubleArray, imag: DoubleArray): Boolean {
        if (!loaded || real.size < 2 || real.size != imag.size) return false
        return runCatching { nativeFftInPlace(real, imag) }.getOrDefault(false)
    }

    @JvmStatic private external fun nativeVersion(): Int
    @JvmStatic private external fun nativeExtractPalette(argb: IntArray, limit: Int, reduced: Int): IntArray?
    @JvmStatic private external fun nativeBuildPeakLod(data: ByteArray, factor: Int): ByteArray?
    @JvmStatic private external fun nativeReducePcmPeaks(pcm: ShortArray, channels: Int, samplesPerBin: Int): ByteArray?
    @JvmStatic private external fun nativeFftMagnitudeHann(frame: DoubleArray): DoubleArray?
    @JvmStatic private external fun nativeFftInPlace(real: DoubleArray, imag: DoubleArray): Boolean
}
