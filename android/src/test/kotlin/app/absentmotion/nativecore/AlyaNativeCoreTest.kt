package app.absentmotion.nativecore

import app.absentmotion.audio.AudioPeaks
import app.absentmotion.effects.Palettes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AlyaNativeCoreTest {
    @Test fun paletteExtractionWorksWithOrWithoutNativeLibrary() {
        val pixels = IntArray(512) { i ->
            val r = (i * 5) and 0xFF
            val g = (i * 11) and 0xFF
            val b = (i * 19) and 0xFF
            (0xFF shl 24) or (r shl 16) or (g shl 8) or b
        }
        val palette = Palettes.fromPixels(pixels, limit = 16, reduced = 8)
        assertTrue(palette.isNotEmpty())
        assertTrue(palette.size <= 8)
    }

    @Test fun audioPeaksLodComputesAccurateMaxBins() {
        val raw = ByteArray(64)
        raw[3] = 40
        raw[15] = 120
        raw[16] = 90
        raw[63] = 100
        val peaks = AudioPeaks(raw)
        assertEquals(120f / 255f, peaks.peak(0.0, 150.0), 0.01f)
        assertEquals(120f / 255f, peaks.peak(0.0, 630.0), 0.01f)
    }

    @Test fun invalidInputsReturnSafely() {
        assertEquals(null, AlyaNativeCore.extractPalette(IntArray(0), 8, 8))
        assertEquals(null, AlyaNativeCore.buildPeakLod(ByteArray(0), 16))
        assertEquals(null, AlyaNativeCore.fftMagnitudeHann(DoubleArray(1)))
    }
}
