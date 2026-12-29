
# Recipe for cargo 20261224
# This corresponds to rust release 1.101.0

def get_by_triple(hashes, triple):
    try:
        return hashes[triple]
    except:
        raise bb.parse.SkipRecipe("Unsupported triple: %s" % triple)

def cargo_md5(triple):
    HASHES = {
        "aarch64-unknown-linux-gnu": "6433a62e3d0ca8bf528da73c5aca3d3b",
        "arm-unknown-linux-gnueabi": "2c312f3f79e9b77b291298c5aa68944a",
        "arm-unknown-linux-gnueabihf": "87127d3e6bcacdd8f47e629b17e8c826",
        "armv7-unknown-linux-gnueabihf": "8b1ca19a2b2cf685944447a58b58a181",
        "i686-unknown-linux-gnu": "5b77342c7cd4b8f033d5558ec9ac3074",
        "x86_64-unknown-linux-gnu": "465567821809c1e606996fc12b6e9313",
    }
    return get_by_triple(HASHES, triple)

def cargo_sha256(triple):
    HASHES = {
        "aarch64-unknown-linux-gnu": "c7dba92f269b2f21f8fb0d3448c1eb2dbc09c00e898c4eada52cf97b3fe965db",
        "arm-unknown-linux-gnueabi": "e63a033aa4500736a1c32c8a23aaf685049ecc37973d3f165e7a0b89f3f8737c",
        "arm-unknown-linux-gnueabihf": "8ab2dcd7fc1ad547b9d61f41b6da5ae82e77d5f946d21252e690b675ec2f3015",
        "armv7-unknown-linux-gnueabihf": "d8bc2d4d6a72b2579afb401a0d2adf1d75660151f8bfbcdfe3d4b34ca3482dfa",
        "i686-unknown-linux-gnu": "fb3d899a1964b3f7a9b5962864d2a349f18a135fb3af737f7e4cfa5395ff805b",
        "x86_64-unknown-linux-gnu": "ce12b77796b5b23e6acde90bf349c5b60784eafedbcbfbcf49c45de8b8335cdc",
    }
    return get_by_triple(HASHES, triple)

def cargo_url(triple):
    URLS = {
        "aarch64-unknown-linux-gnu": "https://static.rust-lang.org/dist/2026-12-24/cargo-1.101.0-aarch64-unknown-linux-gnu.tar.gz",
        "arm-unknown-linux-gnueabi": "https://static.rust-lang.org/dist/2026-12-24/cargo-1.101.0-arm-unknown-linux-gnueabi.tar.gz",
        "arm-unknown-linux-gnueabihf": "https://static.rust-lang.org/dist/2026-12-24/cargo-1.101.0-arm-unknown-linux-gnueabihf.tar.gz",
        "armv7-unknown-linux-gnueabihf": "https://static.rust-lang.org/dist/2026-12-24/cargo-1.101.0-armv7-unknown-linux-gnueabihf.tar.gz",
        "i686-unknown-linux-gnu": "https://static.rust-lang.org/dist/2026-12-24/cargo-1.101.0-i686-unknown-linux-gnu.tar.gz",
        "x86_64-unknown-linux-gnu": "https://static.rust-lang.org/dist/2026-12-24/cargo-1.101.0-x86_64-unknown-linux-gnu.tar.gz",
    }
    return get_by_triple(URLS, triple)

DEPENDS += "rust-bin-cross-${TARGET_ARCH} (= 1.101.0)"

LIC_FILES_CHKSUM = "\
    file://LICENSE-APACHE;md5=71b224ca933f0676e26d5c2e2271331c \
    file://LICENSE-MIT;md5=b377b220f43d747efdec40d69fcaa69d \
"

require cargo-bin-cross.inc
