package com.feelime.ime

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/** Exercises the exact public archives linked by docs/offline-models.md. */
class OfflineModelArchiveTest {
    @get:Rule val tmp = TemporaryFolder()

    @Test fun officialArchivesImportAgainstCommittedManifest() {
        val directory = System.getenv("FEELIME_MODEL_ARCHIVE_DIR")
        assumeTrue("Set FEELIME_MODEL_ARCHIVE_DIR to the verified download cache", directory != null)
        val manifestFile = sequenceOf(File("../models/manifest.json"), File("models/manifest.json"))
            .first { it.isFile }
        val manifest = ModelManifest.parse(manifestFile.readText())
        val archives = mapOf(
            "asr-streaming" to "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20-mobile.tar.bz2",
            "asr-final" to "sherpa-onnx-paraformer-zh-small-2024-03-09.tar.bz2",
            "punctuation" to "sherpa-onnx-punct-ct-transformer-zh-en-vocab272727-2024-04-12-int8.tar.bz2",
        )
        for ((role, archive) in archives) {
            val model = manifest.byRole(role) ?: error("Missing $role")
            assertTrue(model.verified)
            File(directory!!, archive).inputStream().use {
                ModelArchiveImporter().importArchive(it, model, File(tmp.root, role))
            }
            assertTrue(model.files.all { File(tmp.root, "$role/${it.path.substringAfter('/')}").isFile })
        }
    }
}
