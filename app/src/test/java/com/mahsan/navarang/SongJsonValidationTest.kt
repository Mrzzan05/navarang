package com.mahsan.navarang

import com.mahsan.navarang.data.model.Pitch
import com.mahsan.navarang.data.model.Song
import com.mahsan.navarang.data.model.SongIndex
import kotlinx.serialization.json.Json
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class SongJsonValidationTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun allBundledSongJsonFilesAreValid() {
        val songsDir = File("src/main/assets/songs")
        assertTrue("songs directory must exist at ${songsDir.absolutePath}", songsDir.exists())

        val indexFile = File(songsDir, "index.json")
        assertTrue("index.json must exist", indexFile.exists())

        val index = json.decodeFromString<SongIndex>(indexFile.readText())
        assertFalse("index.json must not be empty", index.songs.isEmpty())

        index.songs.forEach { songId ->
            val file = File(songsDir, "$songId.json")
            assertTrue("Missing song file: $songId.json", file.exists())

            val song = json.decodeFromString<Song>(file.readText())
            assertTrue("Song title must not be blank in $songId", song.title.isNotBlank())
            assertFalse("Song must have at least one step in $songId", song.steps.isEmpty())

            song.steps.forEach { step ->
                assertFalse("Step ${step.id} in $songId has no notes", step.notes.isEmpty())
                step.notes.forEach { note ->
                    val pitch = Pitch.fromSymbol(note.pitch)
                    assertNotNull("Invalid pitch '${note.pitch}' in $songId", pitch)
                    val validOctave = note.octave in 1..2 || (note.octave == 3 && pitch == Pitch.C)
                    assertTrue("Invalid octave ${note.octave} for ${note.pitch} in $songId", validOctave)
                    assertTrue("Beats must be > 0 in $songId", note.beats > 0.0)
                }
            }
        }
    }
}
