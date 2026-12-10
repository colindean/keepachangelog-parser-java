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
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Map;

public class SyntheticChangelogTest {

    @Test
    public void test_generated_changelog_parses_to_the_expected_entries() {
        SyntheticChangelog changelog = SyntheticChangelog.withEntries(3);
        ChangelogData data = new ChangelogParser().parse(changelog.getMarkdown());

        assertEquals(3, data.getEntries().size());
        assertEquals(Arrays.asList("1.0.0", "1.1.0", "1.2.0"),
                new ArrayList<>(changelog.getExpectedDates().keySet()));
        for (Map.Entry<String, Date> expected : changelog.getExpectedDates().entrySet()) {
            ChangelogEntry entry = data.getEntryForVersion(expected.getKey()).get();
            assertEquals(expected.getValue(), entry.getDate());
            assertEquals(1, entry.getSections().size());
            ChangelogSection section = entry.getSections().first();
            assertEquals("Added", section.getName());
            assertEquals(1, section.getItems().size());
        }
    }

    @Test
    public void test_generated_entries_have_distinct_dates() {
        Map<String, Date> dates = SyntheticChangelog.withEntries(10).getExpectedDates();
        assertEquals(10, dates.values().stream().distinct().count());
    }

    @Test
    public void test_generated_changelog_with_no_entries_has_only_a_title() {
        SyntheticChangelog changelog = SyntheticChangelog.withEntries(0);
        assertEquals(Collections.emptyMap(), changelog.getExpectedDates());
        ChangelogData data = new ChangelogParser().parse(changelog.getMarkdown());
        assertEquals("project name", data.getProjectName());
        assertTrue(data.getEntries().isEmpty());
    }

    @Test
    public void test_expected_dates_cannot_be_changed() {
        Map<String, Date> dates = SyntheticChangelog.withEntries(1).getExpectedDates();
        assertThrows(UnsupportedOperationException.class, () -> dates.clear());
    }
}
