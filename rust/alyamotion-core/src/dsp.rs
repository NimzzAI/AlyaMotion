#![forbid(unsafe_code)]

use std::f64::consts::PI;

pub fn fft_magnitude_hann(frame: &[f64]) -> Option<Vec<f64>> {
    let n = frame.len();
    if n < 2 || !n.is_power_of_two() {
        return None;
    }
    let mut re = vec![0.0f64; n];
    let mut im = vec![0.0f64; n];
    let mut win_sum = 0.0f64;
    let inv_n = (2.0 * PI) / (n as f64);
    for i in 0..n {
        let w = 0.5 - 0.5 * (inv_n * (i as f64)).cos();
        win_sum += w;
        re[i] = frame[i] * w;
    }
    let norm = if win_sum > 0.0 { 2.0 / win_sum } else { 1.0 };

    let mut j = 0usize;
    for i in 1..n {
        let mut bit = n >> 1;
        while (j & bit) != 0 {
            j ^= bit;
            bit >>= 1;
        }
        j ^= bit;
        if i < j {
            re.swap(i, j);
            im.swap(i, j);
        }
    }

    let mut size = 2usize;
    while size <= n {
        let half = size >> 1;
        let angle_step = -2.0 * PI / (size as f64);
        let w_step_r = angle_step.cos();
        let w_step_i = angle_step.sin();
        let mut start = 0usize;
        while start < n {
            let mut wr = 1.0f64;
            let mut wi = 0.0f64;
            for k in 0..half {
                let u_idx = start + k;
                let v_idx = u_idx + half;
                let tr = wr * re[v_idx] - wi * im[v_idx];
                let ti = wr * im[v_idx] + wi * re[v_idx];
                re[v_idx] = re[u_idx] - tr;
                im[v_idx] = im[u_idx] - ti;
                re[u_idx] += tr;
                im[u_idx] += ti;
                let next_wr = wr * w_step_r - wi * w_step_i;
                wi = wr * w_step_i + wi * w_step_r;
                wr = next_wr;
            }
            start += size;
        }
        size <<= 1;
    }

    let half_bins = (n / 2) + 1;
    let mut mag = Vec::with_capacity(half_bins);
    for i in 0..half_bins {
        mag.push(re[i].hypot(im[i]) * norm);
    }
    Some(mag)
}

pub fn fft_in_place(re: &mut [f64], im: &mut [f64]) -> bool {
    let n = re.len();
    if n < 2 || n != im.len() || !n.is_power_of_two() {
        return false;
    }
    let mut j = 0usize;
    for i in 1..n {
        let mut bit = n >> 1;
        while (j & bit) != 0 {
            j ^= bit;
            bit >>= 1;
        }
        j ^= bit;
        if i < j {
            re.swap(i, j);
            im.swap(i, j);
        }
    }
    let mut size = 2usize;
    while size <= n {
        let half = size >> 1;
        let angle_step = -2.0 * PI / (size as f64);
        let w_step_r = angle_step.cos();
        let w_step_i = angle_step.sin();
        let mut start = 0usize;
        while start < n {
            let mut wr = 1.0f64;
            let mut wi = 0.0f64;
            for k in 0..half {
                let u_idx = start + k;
                let v_idx = u_idx + half;
                let tr = wr * re[v_idx] - wi * im[v_idx];
                let ti = wr * im[v_idx] + wi * re[v_idx];
                re[v_idx] = re[u_idx] - tr;
                im[v_idx] = im[u_idx] - ti;
                re[u_idx] += tr;
                im[u_idx] += ti;
                let next_wr = wr * w_step_r - wi * w_step_i;
                wi = wr * w_step_i + wi * w_step_r;
                wr = next_wr;
            }
            start += size;
        }
        size <<= 1;
    }
    true
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn detects_pure_sine_bin() {
        let n = 256usize;
        let target_bin = 16usize;
        let frame: Vec<f64> = (0..n)
            .map(|i| (2.0 * PI * (target_bin as f64) * (i as f64) / (n as f64)).sin())
            .collect();
        let mag = fft_magnitude_hann(&frame).expect("valid power of two");
        assert_eq!(mag.len(), n / 2 + 1);
        let (peak_idx, _) = mag
            .iter()
            .enumerate()
            .max_by(|a, b| a.1.total_cmp(b.1))
            .unwrap();
        assert_eq!(peak_idx, target_bin);
    }

    #[test]
    fn rejects_non_power_of_two() {
        assert!(fft_magnitude_hann(&[0.0; 100]).is_none());
    }
}
