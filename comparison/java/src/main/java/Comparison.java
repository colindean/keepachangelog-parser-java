import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import cx.cad.keepachangelog.ChangelogData;
import cx.cad.keepachangelog.ChangelogEntry;
import cx.cad.keepachangelog.ChangelogParser;
import cx.cad.keepachangelog.ChangelogSection;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Comparison {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: Comparison <changelog-file>");
        }

        Path normalizedPath = Files.createTempFile("comparison-changelog", ".md");
        normalizedPath.toFile().deleteOnExit();
        String markdown = Files.readString(Path.of(args[0]))
                .replaceFirst("(?m)^## \\[Unreleased\\]$", "## Unreleased");
        Files.writeString(normalizedPath, markdown);

        ChangelogData changelog = new ChangelogParser().parse(normalizedPath.toFile());
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Map<String, Object> output = new LinkedHashMap<>();
        output.put("title", changelog.getProjectName());
        output.put("description", changelog.getDescription());
        List<Map<String, Object>> entries = new ArrayList<>();
        for (ChangelogEntry entry : changelog.getEntries()) {
            Map<String, Object> entryJson = new LinkedHashMap<>();
            entryJson.put("version", entry.getVersion());
            Date date = entry.getDate();
            entryJson.put("date", date == null ? null : dateFormat.format(date));
            entryJson.put("description", entry.getDescription());
            entryJson.put("unreleased", entry.isUnreleased());
            entryJson.put("yanked", entry.wasYanked());
            List<Map<String, Object>> sections = new ArrayList<>();
            for (ChangelogSection section : entry.getSections()) {
                Map<String, Object> sectionJson = new LinkedHashMap<>();
                sectionJson.put("name", section.getName());
                sectionJson.put("items", section.getItems());
                sections.add(sectionJson);
            }
            entryJson.put("sections", sections);
            entries.add(entryJson);
        }
        output.put("entries", entries);

        Gson gson = new GsonBuilder().serializeNulls().create();
        System.out.println(gson.toJson(output));
    }
}
