package cx.cad.keepachangelog;

import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestChangelogTest {
    @Test
    public void test_resource_factory_reuses_instance() {
        TestChangelog first = TestChangelog.fromResource("CHANGELOG-basic.md");
        TestChangelog second = TestChangelog.fromResource("CHANGELOG-basic.md");

        assertSame(first, second);
    }

    @Test
    public void test_file_and_contents_are_memoized() {
        TestChangelog changelog = TestChangelog.fromResource("CHANGELOG-basic.md");

        File firstFile = changelog.getFile();
        File secondFile = changelog.getFile();
        String firstContents = changelog.readFile();
        String secondContents = changelog.readFile();

        assertSame(firstFile, secondFile);
        assertSame(firstContents, secondContents);
        assertTrue(firstFile.isFile());
    }
}
