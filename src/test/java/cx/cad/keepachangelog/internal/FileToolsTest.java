package cx.cad.keepachangelog.internal;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FileToolsTest {
    @Test
    public void listToPathJoinsPathComponents() {
        assertEquals(
                String.join(File.separator, Arrays.asList("src", "test", "resources")),
                FileTools.listToPath(Arrays.asList("src", "test", "resources")));
    }

    @Test
    public void readFileReadsUtf8Text() throws IOException {
        Path file = Files.createTempFile("changelog-", ".md");
        Files.writeString(file, "Unreleased -- café");

        try {
            assertEquals("Unreleased -- café", FileTools.readFile(file.toFile()));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test
    public void readFileWrapsMissingFileError() throws IOException {
        Path missing = Files.createTempFile("missing-changelog-", ".md");
        Files.deleteIfExists(missing);

        RuntimeException error = assertThrows(RuntimeException.class,
                () -> FileTools.readFile(missing.toFile()));

        assertInstanceOf(IOException.class, error.getCause());
        assertEquals("Something happened while loading " + missing.toFile().getAbsolutePath(),
                error.getMessage());
    }
}
