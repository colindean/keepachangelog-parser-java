package cx.cad.keepachangelog;

import cx.cad.keepachangelog.internal.FileTools;

import java.io.File;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Memoized test fixture for a changelog resource.
 */
public class TestChangelog {
    public static final String RESOURCES_DIRECTORY =
            String.join(File.separator, Arrays.asList("src", "test", "resources"));

    private static final Map<String, TestChangelog> INSTANCES = new ConcurrentHashMap<>();

    private final String fileName;
    private File file;
    private String contents;

    public TestChangelog(String fileName) {
        this.fileName = fileName;
    }

    public static TestChangelog fromResource(String fileName) {
        return INSTANCES.computeIfAbsent(fileName, TestChangelog::new);
    }

    public synchronized File getFile() {
        if (file == null) {
            file = new File(String.join(File.separator,
                    Arrays.asList(RESOURCES_DIRECTORY, fileName)));
        }
        return file;
    }

    public synchronized String readFile() {
        if (contents == null) {
            contents = FileTools.readFile(getFile());
        }
        return contents;
    }

    public String getFileName() {
        return fileName;
    }
}
