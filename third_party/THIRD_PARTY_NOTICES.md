# Feelime third-party notices

The audited component, version, archive hash, build recipe, APK path,
modification statement and corresponding-source method are recorded in
[`manifest.json`](manifest.json). Complete license and upstream NOTICE texts
are stored under [`licenses/`](licenses/); [`NOTICE.md`](NOTICE.md) is the
human-readable index.

The shipped closure includes librime and its static/embedded dependencies (including
RapidJSON 1.1.0 and its bundled msinttypes notice through OpenCC), Rime
prelude/essay/luna-pinyin data, Hunspell, the selected French and Russian
dictionaries, Mozc, the Mozc dictionary notices, and the Abseil, Protobuf and
zlib code materialized into Mozc's Android library. Build-only Bazel modules
and their exact cache records are bound by the two manifests under
`scripts/research/builder-provenance/`.

No binary assets were extracted from third-party IME APKs. Source-level ports
are attributed individually: CyimeText.kt ports Cyletix/CyIME commit 3a88673
under GPL-3.0; the retained Ochwpro preprocessing/engine source derives from
ximeiorg/ochwpro (MIT). The ochwpro weights and vocabulary are withheld from
this distribution pending provenance and dataset-rights verification.
The independently authored double-pinyin schema implements a public mapping.

The streaming bilingual Zipformer hotword tokenizer vocabulary is distributed
unchanged under Apache-2.0. Its upstream revision, SHA-256, matching model token
hash, and model-card license evidence are recorded in
[`asr-hotwords.json`](asr-hotwords.json). This small vocabulary is included in
both full and thin APKs and is distinct from the punctuation model vocabulary.

sherpa-onnx 1.13.6 is modified by the context-decoder patch under
`scripts/research/patches/`. The patch applies hotword scores before pruning
and preserves the original blank/nonblank probability mass; only the explicit
`modified_beam_search_context` method opts in. Source, base AAR and static
ONNX Runtime hashes, NDK version and the two supported ABIs are pinned in
`scripts/research/build-sherpa-context.py`. That recipe retains the upstream
Kotlin API, licenses and C++ runtime and emits an adjacent provenance JSON.
The corresponding modified source is the pinned upstream revision plus this
repository's patch (Apache-2.0); no speech recordings are distributed.

OkHttp 4.12.0 and Okio JVM 3.6.0 are distributed unmodified under Apache-2.0.
Their fixed coordinates, upstream sources and artifact hashes are in
[`model-network.json`](model-network.json); complete licenses are in `licenses/`.

Thin-build streaming ASR encoder downloads use the official Apache-2.0
sherpa-onnx mobile archive. Its URL, archive/entry sizes, SHA-256 values and
exact tar entry are recorded in [`model-archive.json`](model-archive.json).
The mixed Chinese-English OfflinePunctuation CT-Transformer is also sourced
from the official sherpa-onnx Apache-2.0 punctuation archive; its archive and
extracted model hashes are recorded in the same manifest. Only its
`model.int8.onnx` entry is packaged.
The archive is streamed through Apache Commons Compress 1.28.0, whose resolved
runtime dependencies are commons-codec 1.19.0, commons-io 2.20.0 and
commons-lang3 3.18.0. Their upstream sources, artifact hashes, and complete
license/NOTICE texts are recorded in `model-archive.json` and `licenses/`.

The optional X-ASR native-punctuation streaming and sentence models are
unmodified Apache-2.0 exports from Gilgamesh-J/X-ASR via k2-fsa/sherpa-onnx.
Their pinned files, source URLs and the derived text BPE vocabulary are recorded
in [`xasr-models.json`](xasr-models.json). Both full and thin APKs contain the
small piece/score vocabulary; model weights are downloaded separately.


Offline distribution audit (2026-12-10):
- ONNX Runtime Android 1.27.0: MIT, Microsoft Corporation. Its complete license
  and upstream ThirdPartyNotices are included under licenses/. The upstream
  aggregate lists optional platform components and is not a claim that every
  listed component (for example Intel MKL) is present in the ARM64 Android build.
- sherpa's static ONNX Runtime 1.27.1 build provenance is recorded by
  scripts/research/build-sherpa-context.py; the exact static-library notice
  closure still needs verification against that upstream binary archive.
- Kotlin, Kotlin coroutines, AndroidX and Guava listenablefuture: Apache-2.0.
  The 51 resolved runtime artifacts, hashes and POM license evidence are in
  runtime-dependencies.json. Extracted artifact LICENSE/NOTICE files are in
  licenses/runtime-artifacts/. Test/build-only dependencies are not shipped.
- decimal.js-light 2.5.1: MIT, Michael Mclaughlin. Its full license is embedded
  in keyboard.js and copied into the packaged license bundle.
- Hunspell: the pinned source offers MPL-1.1 OR GPL-2.0-or-later OR LGPL-2.1-or-later.
  This GPLv3 distribution selects GPLv3 under its GPL-2.0-or-later alternative;
  original copyright and MySpell notices are preserved.
- The full third_party/licenses tree and the project GPL/NOTICE are copied to
  assets/third-party/license-bundle/ during every build.
