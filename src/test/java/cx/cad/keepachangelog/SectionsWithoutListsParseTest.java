/**
 * Copyright 2026 Colin Dean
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

import java.util.Arrays;
import java.util.Collections;

public class SectionsWithoutListsParseTest {

    static ChangelogParser parser;
    static ChangelogData data;

    @BeforeAll
    static public void setup() {
        parser = new ChangelogParser();
        data = parser.parse(TestChangelogs.SECTIONS_WITHOUT_LISTS.readFile());
    }

    @Test
    public void test_parser_gets_all_entries() {
        assertEquals(3, data.getEntries().size());
    }

    @Test
    public void test_parser_gets_no_items_for_prose_only_section() {
        ChangelogEntry entry = data.getEntryForVersion("1.1.0").get();
        assertEquals(1, entry.getSections().size());
        ChangelogSection section = entry.getSections().first();
        assertEquals("Changed", section.getName());
        assertEquals(Collections.emptyList(), section.getItems());
    }

    @Test
    public void test_parser_gets_no_items_for_prose_only_section_in_last_entry() {
        ChangelogEntry entry = data.getEntryForVersion("1.0.0").get();
        assertEquals(2, entry.getSections().size());
        ChangelogSection section = entry.getSections().last();
        assertEquals("Security", section.getName());
        assertEquals(Collections.emptyList(), section.getItems());
    }

    @Test
    public void test_parser_keeps_items_of_section_after_prose_only_section() {
        ChangelogEntry entry = data.getEntryForVersion("1.0.0").get();
        ChangelogSection section = entry.getSections().first();
        assertEquals("Fixed", section.getName());
        assertEquals(Collections.singletonList("Fixed a bug"), section.getItems());
    }

    @Test
    public void test_parser_gets_numbered_list_items() {
        ChangelogEntry entry = data.getEntryForVersion("1.2.0").get();
        ChangelogSection section = entry.getSections().first();
        assertEquals("Added", section.getName());
        assertEquals(Arrays.asList("First numbered change", "Second numbered change"), section.getItems());
    }
}
