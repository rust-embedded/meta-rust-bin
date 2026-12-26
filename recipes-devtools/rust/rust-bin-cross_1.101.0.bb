
def get_by_triple(hashes, triple):
    try:
        return hashes[triple]
    except:
        raise bb.parse.SkipRecipe("Unsupported triple: %s" % triple)


def rust_std_md5(triple):
    HASHES = {
        "aarch64-unknown-linux-gnu": "c315762f45d5ef77d85da2d34ff6f56d",
        "aarch64-unknown-linux-musl": "99b0f1c6b00729805fd9d872c13ba3f8",
        "arm-unknown-linux-gnueabi": "95667065fca4ab0aefdf14c196fdebed",
        "arm-unknown-linux-gnueabihf": "d80209ca8153fd2aa73eb1d719ce5b0c",
        "armv5te-unknown-linux-gnueabi": "9bf5bce6ce0f3a2423a524b0f9aa5f45",
        "armv5te-unknown-linux-musleabi": "e6e9c76c37a85c34351d48d49a1cd6ce",
        "armv7-unknown-linux-gnueabihf": "9ca9bcf0ed7735e8fe5e2856126544cf",
        "armv7-unknown-linux-musleabihf": "982ed403bee8f9561d64127f4c714d41",
        "i686-unknown-linux-gnu": "012ff00aca99e8f90cbb88e355fb15e6",
        "powerpc-unknown-linux-gnu": "c7138dff2ab45956b5ec25433aa927a5",
        "x86_64-unknown-linux-gnu": "c4f6e1ee7f04dcc89e9dd337c404db73",
        "riscv64gc-unknown-linux-gnu": "b88293255cb9b2f97e742d5e2d119743",
        "thumbv7neon-unknown-linux-gnueabihf": "f271aeafaa5f1099f0c1c141e8845801",
        "wasm32-unknown-unknown": "2a610f915a72a7301313d12cbda63c26",
    }
    return get_by_triple(HASHES, triple)

def rust_std_sha256(triple):
    HASHES = {
        "aarch64-unknown-linux-gnu": "d6bdb326c46870974f3fdadc990a6ee6aeba72214a9c640d9a4b1025a5f8d9ee",
        "aarch64-unknown-linux-musl": "20f31f7d2bdd80cb094d6c5ca81938f8f5ca09fd43d9f366d28f8bf82b8c5d67",
        "arm-unknown-linux-gnueabi": "65da08c36d8a1abb8240af6c69ff258fc7231c5e8002986955a011b8c7f78fc8",
        "arm-unknown-linux-gnueabihf": "bdd3323a3c006f13a2801c52ff9179f9fd4ae741b53752015dadda096c64b294",
        "armv5te-unknown-linux-gnueabi": "c6092651ed4b70fa015b79716e761b31e307edbea6af9f52079e9b4a1256025c",
        "armv5te-unknown-linux-musleabi": "74f92f9b6846527a0bac3e8e0b8730b3e7d024549bea02953c80435dbbfbc047",
        "armv7-unknown-linux-gnueabihf": "242c58e0a7060fee66a93570318782d72624a54ffacea71820e8952fd782a3d1",
        "armv7-unknown-linux-musleabihf": "abb864f4495c9aa6d853c0efa00186750d4626389e4092977dc86508194fa9bc",
        "i686-unknown-linux-gnu": "35def9f638f6dabd0989f304437adf80a1ce5ef27f91a22eebfda01fc12fd76b",
        "powerpc-unknown-linux-gnu": "7ef46bccce9a500f2998ec1952626224991f6f3514b6e23706d98dcacd3b4513",
        "x86_64-unknown-linux-gnu": "fe004d41e7f51c02ab140c5f1e0ce0fbed7a35d616a5161db7d412411ac8e639",
        "riscv64gc-unknown-linux-gnu": "58ee80da1b70178a772fa5a87779c7d93d0b0f223f30b9133e51c2ce5bb4cc73",
        "thumbv7neon-unknown-linux-gnueabihf": "face0f30fb9664b4a7b5eb0e0e1232eea0002d40ada8cead5bf365af3f6f2f2c",
        "wasm32-unknown-unknown": "b9dbcfcb42c409a31812fc51221311ba14673e5704a980c9554eeddaab35b362",
    }
    return get_by_triple(HASHES, triple)

def rustc_md5(triple):
    HASHES = {
        "aarch64-unknown-linux-gnu": "a9046174aa067a525e8285d058685c85",
        "arm-unknown-linux-gnueabi": "3bc68f88d644108d871d139c8bd02b00",
        "arm-unknown-linux-gnueabihf": "396c51cf92d94396bac701e36e11a9d3",
        "armv7-unknown-linux-gnueabihf": "0fe3e5a2749e7ee4d918253bd28337e4",
        "i686-unknown-linux-gnu": "d1fcd447493ac32011f6605f1739648a",
        "x86_64-unknown-linux-gnu": "7b72d422d5798ecc42ce8ba0646a49c4",
    }
    return get_by_triple(HASHES, triple)

def rustc_sha256(triple):
    HASHES = {
        "aarch64-unknown-linux-gnu": "2a86197efb0e64a15d660a7ac3b0cd9692ce587dde46b312fa382ced6e815a80",
        "arm-unknown-linux-gnueabi": "6a987c1cf44174bb809104d94c89352a5e3c1aec0cb6c6a873b5b21c112687b6",
        "arm-unknown-linux-gnueabihf": "df95a860d8afea6541879fd88784d14974bc890aea41aba6b5ee6278ea4a1861",
        "armv7-unknown-linux-gnueabihf": "afca0f54b9f7d7ffbb0e4063d10873817797df18ffc7e7984b8e4165cd4f2ac4",
        "i686-unknown-linux-gnu": "4a11ff1b987f141d5a73406d1e5bc00ff514899dd0b9f5421003562880609d17",
        "x86_64-unknown-linux-gnu": "497c0839ffd7eefce34383e5f49b4eaed0d5b628f07dbf2d83949973210fae56",
    }
    return get_by_triple(HASHES, triple)

LIC_FILES_CHKSUM = "file://COPYRIGHT;md5=11a3899825f4376896e438c8c753f8dc"

require rust-bin-cross.inc
