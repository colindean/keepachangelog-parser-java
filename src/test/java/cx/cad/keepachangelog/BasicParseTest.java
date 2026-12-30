/**
 * Copyright 2017 Colin Dean
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package cx.cad.keepachangelog;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class BasicParseTest {

    private static final Date DATE_2017_JUNE_6 = Date.from(
            java.time.LocalDate.of(2017, 6, 6)
                    .atStartOfDay(java.time.ZoneId.systemDefault())
                    .toInstant());

    static ChangelogParser parser;
    static ChangelogData data;

    @BeforeAll
    static public void setup() {
        parser = new ChangelogParser();
        data = parser.parse(TestChangelogs.BASIC);
    }

    @Test
    public void test_file_parser_same_as_string_parser() {
        ChangelogData dataFromJavaFile = parser.parse(TestChangelogs.getTestFile("CHANGELOG-basic.md"));
        assertEquals(data, dataFromJavaFile);
    }

    @Test
    public void test_parser_gets_projectName() {
        assertEquals("project name", data.getProjectName());
    }

    @Test
    public void test_parser_gets_description() {
        assertTrue(data.getDescription().contains("semver.org"));
        assertTrue(data.getDescription().contains("notable changes"));
    }

    @Test
    public void test_parser_gets_entry_date() {
        Iterator<ChangelogEntry> it = data.getEntries().iterator();
        assertTrue(it.hasNext());
        assertEquals(DATE_2017_JUNE_6, it.next().getDate());
    }

    @Test
    public void test_parser_gets_entry_version() {
        Iterator<ChangelogEntry> it = data.getEntries().iterator();
        assertTrue(it.hasNext());
        assertEquals("1.1.0", it.next().getVersion());
    }

    @Test
    public void test_parser_gets_three_sections_for_1p0p0() {
        ChangelogEntry[] entries = data.getEntries().toArray(new ChangelogEntry[0]);
        ChangelogEntry lastEntry = entries[entries.length - 1];
        assertEquals("1.0.0", lastEntry.getVersion());
        assertEquals(3, lastEntry.getSections().size());

        ChangelogSection[] sections = lastEntry.getSections().toArray(new ChangelogSection[0]);
        List<String> items = sections[1].getItems();
        assertEquals(2, items.size());
    }

    @Test
    public void test_parser_gets_changed_content() {
        ChangelogEntry[] entries = data.getEntries().toArray(new ChangelogEntry[0]);
        ChangelogEntry lastEntry = entries[entries.length - 1];
        ChangelogSection[] sections = lastEntry.getSections().toArray(new ChangelogSection[0]);
        List<String> items = sections[1].getItems();

        assertTrue(items.get(0).contains("Frobnosticators"));
    }

    @Test
    public void test_parser_gets_specific_version() {
        assertEquals("1.1.0", data.getEntryForVersion("1.1.0").get().getVersion());
        assertEquals("1.0.0", data.getEntryForVersion("1.0.0").get().getVersion());
    }

    @Test
    public void test_parser_does_not_get_specific_version_when_missing() {
        assertEquals(Optional.empty(), data.getEntryForVersion("9.1.1"));
    }
}
