#![forbid(unsafe_code)]

pub fn build_lod(data: &[u8], factor: usize) -> Vec<u8> {
    if data.is_empty() || factor == 0 {
        return Vec::new();
    }
    let out_len = (data.len() + factor - 1) / factor;
    let mut out = Vec::with_capacity(out_len);
    for chunk in data.chunks(factor) {
        let mut max_val = 0u8;
        for &b in chunk {
            if b > max_val {
                max_val = b;
            }
        }
        out.push(max_val);
    }
    out
}

pub fn reduce_pcm_i16_peaks(samples: &[i16], channels: usize, samples_per_bin: usize) -> Vec<u8> {
    if samples.is_empty() || channels == 0 || samples_per_bin == 0 {
        return Vec::new();
    }
    let frames = samples.len() / channels;
    if frames == 0 {
        return Vec::new();
    }
    let bin_stride = samples_per_bin.saturating_mul(channels);
    if bin_stride == 0 {
        return Vec::new();
    }
    let bins = (samples.len() + bin_stride - 1) / bin_stride;
    let mut out = Vec::with_capacity(bins);
    for chunk in samples.chunks(bin_stride) {
        let mut peak: i32 = 0;
        for &s in chunk {
            let a = (s as i32).abs();
            if a > peak {
                peak = a;
            }
        }
        let scaled = ((peak.min(32767) * 255 + 16383) / 32767) as u8;
        out.push(scaled);
    }
    out
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn lod_downsamples_by_max() {
        let mut data = vec![0u8; 35];
        data[3] = 42;
        data[15] = 200;
        data[16] = 17;
        data[34] = 99;
        let lod16 = build_lod(&data, 16);
        assert_eq!(lod16, vec![200, 17, 99]);
    }

    #[test]
    fn pcm_reduction_maps_full_scale_to_255() {
        let samples = [0i16, 16384, -32768, 0, 0, 0, 8192, 0];
        let peaks = reduce_pcm_i16_peaks(&samples, 2, 2);
        assert_eq!(peaks.len(), 2);
        assert_eq!(peaks[0], 255);
        assert!(peaks[1] >= 63 && peaks[1] <= 65);
    }
}
