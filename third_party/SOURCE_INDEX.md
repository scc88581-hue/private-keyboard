# Exact native and dictionary source index

The application source and modifications are in this repository. The pinned upstream
sources below correspond to the binary/data provenance in manifest.json. Download and
verify with scripts/research/fetch-native-engine-inputs.sh; build recipes and patches
are also committed. Preserve access to these sources alongside every binary release.

| Component | License | Pinned source |
| --- | --- | --- |
| librime | BSD-3-Clause | [417db2385f732cb0fa194b497042c42abb897d99](https://github.com/rime/librime/tree/417db2385f732cb0fa194b497042c42abb897d99) |
| darts-clone | BSD-3-Clause | [bundled by pinned librime](https://github.com/s-yata/darts-clone/tree/bundled by pinned librime) |
| utf8cpp | BSL-1.0 | [bundled by pinned librime](https://github.com/nemtrif/utfcpp/tree/bundled by pinned librime) |
| x11-keysymdef | MIT-like | [bundled header copy in pinned librime](https://gitlab.freedesktop.org/xorg/proto/xorgproto) |
| rime-prelude | LGPL-3.0-only | [082425ea0684bca36474415d4a0e8db9b016487e](https://github.com/rime/rime-prelude/tree/082425ea0684bca36474415d4a0e8db9b016487e) |
| rime-essay | LGPL-3.0-only | [e9b1a374a6ea015fca5bdd04318924b4483ac35a](https://github.com/rime/rime-essay/tree/e9b1a374a6ea015fca5bdd04318924b4483ac35a) |
| rime-luna-pinyin | LGPL-3.0-only | [56b934b099dfbeab842320f13aa8b461a6ab3e42](https://github.com/rime/rime-luna-pinyin/tree/56b934b099dfbeab842320f13aa8b461a6ab3e42) |
| rime-stroke | LGPL-3.0-only | [1e8fff9b9494ddec23b0cbc526bcfd8171a6fd48](https://github.com/rime/rime-stroke/tree/1e8fff9b9494ddec23b0cbc526bcfd8171a6fd48) |
| boost | BSL-1.0 | [1.89.0](https://github.com/boostorg/boost/tree/1.89.0) |
| glog | BSD-3-Clause | [7b134a5c82c0c0b5698bb6bf7a835b230c5638e4](https://github.com/google/glog/tree/7b134a5c82c0c0b5698bb6bf7a835b230c5638e4) |
| yaml-cpp | MIT | [2f86d13775d119edbb69af52e5f566fd65c6953b](https://github.com/jbeder/yaml-cpp/tree/2f86d13775d119edbb69af52e5f566fd65c6953b) |
| leveldb | BSD-3-Clause | [99b3c03b3284f5886f9ef9a4ef703d57373e61be](https://github.com/google/leveldb/tree/99b3c03b3284f5886f9ef9a4ef703d57373e61be) |
| marisa-trie | BSD-2-Clause | [3e87d53b78e15f2f43783d5e376561a8c9722051](https://github.com/s-yata/marisa-trie/tree/3e87d53b78e15f2f43783d5e376561a8c9722051) |
| opencc | Apache-2.0 | [e9f3bb3fa1d058fe2fd4f096503222854bdc31ab](https://github.com/BYVoid/OpenCC/tree/e9f3bb3fa1d058fe2fd4f096503222854bdc31ab) |
| rapidjson | MIT AND BSD-3-Clause (msinttypes); JSON-license directory documented but not embedded/compiled | [1.1.0; tag object f54b0e47a08782a6131cc3d60f94d038fa6e0a51; bundled by pinned OpenCC](https://github.com/Tencent/rapidjson/tree/1.1.0; tag object f54b0e47a08782a6131cc3d60f94d038fa6e0a51; bundled by pinned OpenCC) |
| hunspell | GPL-2.0-or-later | [f143a42a0b95578c39f8657101624ed44dea6514](https://github.com/hunspell/hunspell/tree/f143a42a0b95578c39f8657101624ed44dea6514) |
| libreoffice-dictionaries | MPL-2.0 AND LicenseRef-Russian-Dictionary-BSD-Like | [32b006a2c22a4ac7e8ed3f03346f7b3d85a970a4](https://github.com/LibreOffice/dictionaries/tree/32b006a2c22a4ac7e8ed3f03346f7b3d85a970a4) |
| mozc | BSD-3-Clause AND LicenseRef-Mozc-Dictionary-Notices | [851c3fe33060d2a6090363e4d7ec44fafde2c03d](https://github.com/google/mozc/tree/851c3fe33060d2a6090363e4d7ec44fafde2c03d) |
| abseil-cpp | Apache-2.0 | [20260107.1](https://github.com/abseil/abseil-cpp/tree/20260107.1) |
| protobuf | BSD-3-Clause | [34.1](https://github.com/protocolbuffers/protobuf/tree/34.1) |
| zlib | Zlib | [1.3.1](https://github.com/madler/zlib/tree/1.3.1) |
| rime-frost | GPL-3.0 | [96278d8](https://github.com/gaboolic/rime-frost/tree/96278d8) |

Additional source records: runtime-dependencies.json (Maven POM URLs and hashes),
asr-hotwords.json, xasr-models.json, decimal-js-light.json, model-archive.json,
and scripts/research/build-sherpa-context.py (patched sherpa and static ORT).

CyIME text cleanup port: https://github.com/Cyletix/CyIME/tree/3a88673 (GPL-3.0).
Retained ochwpro adaptation source: https://github.com/ximeiorg/ochwpro/tree/54c326d33d86cc0754dbea5a36c1448682c8202c (MIT); weights/vocabulary are excluded.
