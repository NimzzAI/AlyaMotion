#![forbid(unsafe_code)]

const SAMPLE_BUDGET: usize = 1 << 16;

#[derive(Clone, Copy)]
struct ColorBox {
    from: usize,
    to: usize,
    channel: u8,
    spread: u8,
}

fn build_box(colors: &[u32], from: usize, to: usize) -> ColorBox {
    let mut best_spread: u8 = 0;
    let mut best_channel: u8 = 0;
    for ch in 0u8..3u8 {
        let shift = 16 - 8 * (ch as u32);
        let mut lo: u8 = 255;
        let mut hi: u8 = 0;
        for &c in &colors[from..to] {
            let v = ((c >> shift) & 0xFF) as u8;
            if v < lo {
                lo = v;
            }
            if v > hi {
                hi = v;
            }
        }
        let spread = hi.saturating_sub(lo);
        if spread > best_spread {
            best_spread = spread;
            best_channel = ch;
        }
    }
    ColorBox {
        from,
        to,
        channel: best_channel,
        spread: best_spread,
    }
}

#[inline]
fn channel_key(rgb: u32, channel: u8) -> u32 {
    match channel {
        1 => (rgb & 0xFF) | (((rgb >> 8) & 0xFF) << 16) | (((rgb >> 16) & 0xFF) << 8),
        2 => ((rgb & 0xFF) << 16) | (rgb & 0xFF00) | ((rgb >> 16) & 0xFF),
        _ => rgb,
    }
}

#[inline]
fn luma_key(rgb: u32) -> u32 {
    let r = (rgb >> 16) & 0xFF;
    let g = (rgb >> 8) & 0xFF;
    let b = rgb & 0xFF;
    r * 299 + g * 587 + b * 114
}

pub fn extract_palette(argb: &[i32], limit: usize, reduced: usize) -> Vec<i32> {
    if argb.is_empty() || limit == 0 || reduced == 0 {
        return Vec::new();
    }
    let mut seen: Vec<u32> = Vec::with_capacity(limit.min(256));
    let mut last: u32 = u32::MAX;
    for &raw in argb {
        let p = raw as u32;
        if (p >> 24) < 128 {
            continue;
        }
        let rgb = p & 0x00FF_FFFF;
        if rgb == last {
            continue;
        }
        last = rgb;
        if !seen.contains(&rgb) {
            seen.push(rgb);
            if seen.len() > limit {
                return median_cut_reduce(argb, reduced);
            }
        }
    }
    seen.into_iter().map(|c| c as i32).collect()
}

pub fn median_cut_reduce(argb: &[i32], limit: usize) -> Vec<i32> {
    if argb.is_empty() || limit == 0 {
        return Vec::new();
    }
    let opaque = argb.iter().filter(|&&p| ((p as u32) >> 24) >= 128).count();
    if opaque == 0 {
        return Vec::new();
    }
    let stride = (opaque / SAMPLE_BUDGET).max(1) | 1;
    let mut samples: Vec<u32> = Vec::with_capacity(opaque / stride + 1);
    let mut seen = 0usize;
    for &raw in argb {
        let p = raw as u32;
        if (p >> 24) >= 128 {
            if seen % stride == 0 {
                samples.push(p & 0x00FF_FFFF);
            }
            seen += 1;
        }
    }
    if samples.is_empty() {
        return Vec::new();
    }

    let mut boxes: Vec<ColorBox> = Vec::with_capacity(limit);
    boxes.push(build_box(&samples, 0, samples.len()));

    while boxes.len() < limit {
        let mut best_idx: Option<usize> = None;
        let mut best_score: u64 = 0;
        for (idx, b) in boxes.iter().enumerate() {
            if b.spread == 0 {
                continue;
            }
            let score = ((b.to - b.from) as u64) * (b.spread as u64);
            if score > best_score {
                best_score = score;
                best_idx = Some(idx);
            }
        }
        let Some(idx) = best_idx else {
            break;
        };
        let big = boxes.swap_remove(idx);
        let ch = big.channel;
        samples[big.from..big.to].sort_unstable_by_key(|&rgb| channel_key(rgb, ch));

        let shift = 16 - 8 * (ch as u32);
        let mid = (big.from + big.to) / 2;
        let pivot = ((samples[mid] >> shift) & 0xFF) as u8;
        let mut cut = mid;
        while cut > big.from && (((samples[cut - 1] >> shift) & 0xFF) as u8) == pivot {
            cut -= 1;
        }
        if cut == big.from {
            cut = mid;
            while cut < big.to && (((samples[cut] >> shift) & 0xFF) as u8) == pivot {
                cut += 1;
            }
        }
        if cut == big.from || cut == big.to {
            boxes.push(ColorBox {
                from: big.from,
                to: big.to,
                channel: big.channel,
                spread: 0,
            });
            break;
        }
        boxes.push(build_box(&samples, big.from, cut));
        boxes.push(build_box(&samples, cut, big.to));
    }

    let mut out: Vec<u32> = Vec::with_capacity(boxes.len());
    for b in boxes {
        let n = (b.to - b.from) as u64;
        if n == 0 {
            continue;
        }
        let mut r: u64 = 0;
        let mut g: u64 = 0;
        let mut bl: u64 = 0;
        for &c in &samples[b.from..b.to] {
            r += ((c >> 16) & 0xFF) as u64;
            g += ((c >> 8) & 0xFF) as u64;
            bl += (c & 0xFF) as u64;
        }
        let avg = ((((r + n / 2) / n) as u32) << 16)
            | ((((g + n / 2) / n) as u32) << 8)
            | (((bl + n / 2) / n) as u32);
        if !out.contains(&avg) {
            out.push(avg);
        }
    }
    out.sort_unstable_by_key(|&rgb| luma_key(rgb));
    out.into_iter().map(|c| c as i32).collect()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn extracts_exact_small_palette_skipping_transparent() {
        let pixels = [
            0x00FF0000u32 as i32,
            0xFF38BDF8u32 as i32,
            0xFFFFFFFFu32 as i32,
            0xFF38BDF8u32 as i32,
        ];
        let result = extract_palette(&pixels, 16, 8);
        assert_eq!(result, vec![0x38BDF8, 0xFFFFFF]);
    }

    #[test]
    fn reduces_gradient_to_bounded_sorted_palette() {
        let mut pixels = Vec::with_capacity(4096);
        for i in 0..4096u32 {
            let r = (i * 7) & 0xFF;
            let g = (i * 13) & 0xFF;
            let b = (i * 29) & 0xFF;
            pixels.push((0xFF00_0000u32 | (r << 16) | (g << 8) | b) as i32);
        }
        let result = extract_palette(&pixels, 16, 8);
        assert!(!result.is_empty());
        assert!(result.len() <= 8);
        for pair in result.windows(2) {
            assert!(luma_key(pair[0] as u32) <= luma_key(pair[1] as u32));
        }
    }
}
