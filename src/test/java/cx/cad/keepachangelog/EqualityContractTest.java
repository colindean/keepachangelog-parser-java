package cx.cad.keepachangelog;

import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

public class EqualityContractTest {
    @Test
    public void changelogDataEqualityContract() throws ParseException {
        ChangelogData first = new ChangelogData("Project", "Description", Collections.emptySet());
        ChangelogData equal = new ChangelogData("Project", "Description", Collections.emptySet());
        ChangelogData differentName = new ChangelogData("Other", "Description", Collections.emptySet());
        ChangelogData differentDescription = new ChangelogData("Project", "Other", Collections.emptySet());
        ChangelogEntry entry = entry("1.0.0", "2026-01-01", "Description");
        ChangelogData differentEntries = new ChangelogData(
                "Project", "Description", Collections.singleton(entry));

        assertEquals(first, first);
        assertEquals(first, equal);
        assertEquals(first.hashCode(), equal.hashCode());
        assertNotEquals(first, null);
        assertNotEquals(first, "Project");
        assertNotEquals(first, differentName);
        assertNotEquals(first, differentDescription);
        assertNotEquals(first, differentEntries);
    }

    @Test
    public void changelogEntryEqualityContract() throws ParseException {
        ChangelogEntry first = entry("1.0.0", "2026-01-01", "Description");
        ChangelogEntry equal = entry("1.0.0", "2026-01-01", "Description");
        ChangelogEntry otherVersion = entry("2.0.0", "2026-01-01", "Description");
        ChangelogEntry otherDate = entry("1.0.0", "2026-01-02", "Description");
        ChangelogEntry otherDescription = entry("1.0.0", "2026-01-01", "Other");

        ChangelogSection section = new ChangelogSection("Added", Collections.singletonList("Change"));
        ChangelogEntry withSection = new ChangelogEntry.Builder()
                .version("1.0.0")
                .date("2026-01-01")
                .description("Description")
                .addSection(section)
                .build();
        ChangelogEntry otherSections = new ChangelogEntry.Builder()
                .version("1.0.0")
                .date("2026-01-01")
                .description("Description")
                .build();

        ChangelogEntry yanked = new ChangelogEntry.Builder()
                .version("1.0.0")
                .date("2026-01-01")
                .wasYanked()
                .build();

        ChangelogEntry unreleased = new ChangelogEntry.Builder()
                .setUnreleased()
                .build();

        assertEquals(first, first);
        assertEquals(first, equal);
        assertEquals(first.hashCode(), equal.hashCode());
        assertNotEquals(first, null);
        assertNotEquals(first, "1.0.0");
        assertNotEquals(first, otherVersion);
        assertNotEquals(first, otherDate);
        assertNotEquals(first, otherDescription);
        assertNotEquals(withSection, otherSections);
        assertNotEquals(first, yanked);
        assertNotEquals(first, unreleased);
        assertNotSame(first, equal);
    }

    @Test
    public void changelogSectionEqualityContract() {
        ChangelogSection first = new ChangelogSection("Added", Collections.singletonList("Change"));
        ChangelogSection equal = new ChangelogSection("Added", Collections.singletonList("Change"));
        ChangelogSection otherName = new ChangelogSection("Fixed", Collections.singletonList("Change"));
        ChangelogSection otherItems = new ChangelogSection("Added", Collections.singletonList("Other"));

        assertEquals(first, first);
        assertEquals(first, equal);
        assertEquals(first.hashCode(), equal.hashCode());
        assertNotEquals(first, null);
        assertNotEquals(first, "Added");
        assertNotEquals(first, otherName);
        assertNotEquals(first, otherItems);
    }

    private ChangelogEntry entry(String version, String date, String description) throws ParseException {
        return new ChangelogEntry.Builder()
                .version(version)
                .date(date)
                .description(description)
                .build();
    }
}
