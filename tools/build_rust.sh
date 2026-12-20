#!/bin/sh
set -eu
cd "$(dirname "$0")/.."
ROOT=$(pwd)
CRATE="$ROOT/rust/alyamotion-core"
OUT_BASE="$ROOT/android/src/main/jniLibs"
NDK="${ANDROID_NDK:-${ANDROID_NDK_HOME:-}}"
if [ -z "$NDK" ] && [ -n "${ANDROID_HOME:-}" ]; then
    NDK=$(ls -d "$ANDROID_HOME"/ndk/* 2>/dev/null | sort -V | tail -n 1 || true)
fi
if [ -z "$NDK" ] || [ ! -d "$NDK" ]; then
    echo "build_rust.sh: ANDROID_NDK is not set or missing" >&2
    exit 1
fi
if ! command -v cargo >/dev/null 2>&1; then
    echo "build_rust.sh: cargo is not installed" >&2
    exit 1
fi
HOST_OS=$(uname -s | tr '[:upper:]' '[:lower:]')
HOST_ARCH=$(uname -m)
case "$HOST_OS-$HOST_ARCH" in
    linux-x86_64) HOST_TAG="linux-x86_64" ;;
    darwin-arm64|darwin-x86_64) HOST_TAG="darwin-x86_64" ;;
    *) HOST_TAG="${HOST_OS}-${HOST_ARCH}" ;;
esac
TOOLCHAIN="$NDK/toolchains/llvm/prebuilt/$HOST_TAG/bin"
API_LEVEL="${RUST_ANDROID_API:-26}"
ABIS="${*:-arm64-v8a}"

build_abi() {
    abi="$1"
    case "$abi" in
        arm64-v8a)
            triple="aarch64-linux-android"
            cc="$TOOLCHAIN/aarch64-linux-android${API_LEVEL}-clang"
            env_key="CARGO_TARGET_AARCH64_LINUX_ANDROID_LINKER"
            rustflags="-C link-arg=-Wl,-z,max-page-size=16384"
            ;;
        armeabi-v7a)
            triple="armv7-linux-androideabi"
            cc="$TOOLCHAIN/armv7a-linux-androideabi${API_LEVEL}-clang"
            env_key="CARGO_TARGET_ARMV7_LINUX_ANDROIDEABI_LINKER"
            rustflags="-C link-arg=-Wl,-z,max-page-size=4096"
            ;;
        x86_64)
            triple="x86_64-linux-android"
            cc="$TOOLCHAIN/x86_64-linux-android${API_LEVEL}-clang"
            env_key="CARGO_TARGET_X86_64_LINUX_ANDROID_LINKER"
            rustflags="-C link-arg=-Wl,-z,max-page-size=16384"
            ;;
        *)
            echo "build_rust.sh: unsupported ABI $abi" >&2
            exit 1
            ;;
    esac
    if [ ! -x "$cc" ]; then
        echo "build_rust.sh: NDK linker not found at $cc" >&2
        exit 1
    fi
    echo "Building alyamotion-core (Rust) for $abi ($triple, API $API_LEVEL)..."
    export "$env_key=$cc"
    export AR="$TOOLCHAIN/llvm-ar"
    export CARGO_ENCODED_RUSTFLAGS=""
    export RUSTFLAGS="$rustflags"
    (cd "$CRATE" && cargo build --release --target "$triple")
    mkdir -p "$OUT_BASE/$abi"
    cp "$CRATE/target/$triple/release/libalyamotion_core.so" "$OUT_BASE/$abi/libalyamotion_core.so"
    "$TOOLCHAIN/llvm-strip" --strip-unneeded "$OUT_BASE/$abi/libalyamotion_core.so" 2>/dev/null || true
    echo "Installed $OUT_BASE/$abi/libalyamotion_core.so"
}

for target_abi in $ABIS; do
    build_abi "$target_abi"
done
