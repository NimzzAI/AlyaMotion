pub mod dsp;
pub mod palette;
pub mod waveform;

use jni::objects::{JByteArray, JClass, JDoubleArray, JIntArray, JShortArray};
use jni::sys::{jboolean, jint, jintArray, jbyteArray, jdoubleArray, JNI_FALSE, JNI_TRUE};
use jni::JNIEnv;
use std::panic::{catch_unwind, AssertUnwindSafe};

#[no_mangle]
pub extern "system" fn Java_app_absentmotion_nativecore_AlyaNativeCore_nativeVersion(
    _env: JNIEnv,
    _class: JClass,
) -> jint {
    1
}

#[no_mangle]
pub extern "system" fn Java_app_absentmotion_nativecore_AlyaNativeCore_nativeExtractPalette(
    mut env: JNIEnv,
    _class: JClass,
    argb: JIntArray,
    limit: jint,
    reduced: jint,
) -> jintArray {
    let result = catch_unwind(AssertUnwindSafe(|| {
        if argb.is_null() || limit <= 0 || reduced <= 0 {
            return std::ptr::null_mut();
        }
        let len = match env.get_array_length(&argb) {
            Ok(n) if n > 0 => n as usize,
            _ => return std::ptr::null_mut(),
        };
        let mut pixels = vec![0i32; len];
        if env.get_int_array_region(&argb, 0, &mut pixels).is_err() {
            return std::ptr::null_mut();
        }
        let colors = palette::extract_palette(&pixels, limit as usize, reduced as usize);
        let out = match env.new_int_array(colors.len() as i32) {
            Ok(arr) => arr,
            Err(_) => return std::ptr::null_mut(),
        };
        if !colors.is_empty() && env.set_int_array_region(&out, 0, &colors).is_err() {
            return std::ptr::null_mut();
        }
        out.into_raw()
    }));
    result.unwrap_or(std::ptr::null_mut())
}

#[no_mangle]
pub extern "system" fn Java_app_absentmotion_nativecore_AlyaNativeCore_nativeBuildPeakLod(
    mut env: JNIEnv,
    _class: JClass,
    data: JByteArray,
    factor: jint,
) -> jbyteArray {
    let result = catch_unwind(AssertUnwindSafe(|| {
        if data.is_null() || factor <= 0 {
            return std::ptr::null_mut();
        }
        let input = match env.convert_byte_array(&data) {
            Ok(bytes) => bytes,
            Err(_) => return std::ptr::null_mut(),
        };
        let lod = waveform::build_lod(&input, factor as usize);
        match env.byte_array_from_slice(&lod) {
            Ok(arr) => arr.into_raw(),
            Err(_) => std::ptr::null_mut(),
        }
    }));
    result.unwrap_or(std::ptr::null_mut())
}

#[no_mangle]
pub extern "system" fn Java_app_absentmotion_nativecore_AlyaNativeCore_nativeReducePcmPeaks(
    mut env: JNIEnv,
    _class: JClass,
    pcm: JShortArray,
    channels: jint,
    samples_per_bin: jint,
) -> jbyteArray {
    let result = catch_unwind(AssertUnwindSafe(|| {
        if pcm.is_null() || channels <= 0 || samples_per_bin <= 0 {
            return std::ptr::null_mut();
        }
        let len = match env.get_array_length(&pcm) {
            Ok(n) if n > 0 => n as usize,
            _ => return std::ptr::null_mut(),
        };
        let mut samples = vec![0i16; len];
        if env.get_short_array_region(&pcm, 0, &mut samples).is_err() {
            return std::ptr::null_mut();
        }
        let peaks = waveform::reduce_pcm_i16_peaks(&samples, channels as usize, samples_per_bin as usize);
        match env.byte_array_from_slice(&peaks) {
            Ok(arr) => arr.into_raw(),
            Err(_) => std::ptr::null_mut(),
        }
    }));
    result.unwrap_or(std::ptr::null_mut())
}

#[no_mangle]
pub extern "system" fn Java_app_absentmotion_nativecore_AlyaNativeCore_nativeFftMagnitudeHann(
    mut env: JNIEnv,
    _class: JClass,
    frame: JDoubleArray,
) -> jdoubleArray {
    let result = catch_unwind(AssertUnwindSafe(|| {
        if frame.is_null() {
            return std::ptr::null_mut();
        }
        let len = match env.get_array_length(&frame) {
            Ok(n) if n >= 2 => n as usize,
            _ => return std::ptr::null_mut(),
        };
        let mut samples = vec![0.0f64; len];
        if env.get_double_array_region(&frame, 0, &mut samples).is_err() {
            return std::ptr::null_mut();
        }
        let Some(mag) = dsp::fft_magnitude_hann(&samples) else {
            return std::ptr::null_mut();
        };
        let out = match env.new_double_array(mag.len() as i32) {
            Ok(arr) => arr,
            Err(_) => return std::ptr::null_mut(),
        };
        if env.set_double_array_region(&out, 0, &mag).is_err() {
            return std::ptr::null_mut();
        }
        out.into_raw()
    }));
    result.unwrap_or(std::ptr::null_mut())
}

#[no_mangle]
pub extern "system" fn Java_app_absentmotion_nativecore_AlyaNativeCore_nativeFftInPlace(
    mut env: JNIEnv,
    _class: JClass,
    real: JDoubleArray,
    imag: JDoubleArray,
) -> jboolean {
    let result = catch_unwind(AssertUnwindSafe(|| {
        if real.is_null() || imag.is_null() {
            return JNI_FALSE;
        }
        let n = match env.get_array_length(&real) {
            Ok(len) if len >= 2 => len as usize,
            _ => return JNI_FALSE,
        };
        let m = match env.get_array_length(&imag) {
            Ok(len) => len as usize,
            _ => return JNI_FALSE,
        };
        if n != m {
            return JNI_FALSE;
        }
        let mut re = vec![0.0f64; n];
        let mut im = vec![0.0f64; n];
        if env.get_double_array_region(&real, 0, &mut re).is_err()
            || env.get_double_array_region(&imag, 0, &mut im).is_err()
        {
            return JNI_FALSE;
        }
        if !dsp::fft_in_place(&mut re, &mut im) {
            return JNI_FALSE;
        }
        if env.set_double_array_region(&real, 0, &re).is_err()
            || env.set_double_array_region(&imag, 0, &im).is_err()
        {
            return JNI_FALSE;
        }
        JNI_TRUE
    }));
    result.unwrap_or(JNI_FALSE)
}
