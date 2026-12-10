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

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Builds a changelog in code, along with what the parser should read from it,
 * for tests that need more entries than a fixture file comfortably holds.
 *
 * Entry {@code i} is version {@code 1.i.0} with one "Added" item, and each
 * entry is released 97 days after the previous one, starting on 2010-01-01.
 */
final class SyntheticChangelog {

    private static final LocalDate FIRST_RELEASE = LocalDate.of(2010, 1, 1);
    private static final int DAYS_BETWEEN_RELEASES = 97;

    private final String markdown;
    private final Map<String, Date> expectedDates;

    private SyntheticChangelog(String markdown, Map<String, Date> expectedDates) {
        this.markdown = markdown;
        this.expectedDates = Collections.unmodifiableMap(expectedDates);
    }

    /**
     * @param entries how many released entries the changelog has
     * @return a changelog with that many entries
     */
    static SyntheticChangelog withEntries(int entries) {
        Map<String, Date> expectedDates = new LinkedHashMap<>();
        StringBuilder markdown = new StringBuilder("# project name\n\n");
        LocalDate date = FIRST_RELEASE;
        for (int i = 0; i < entries; i++) {
            String version = String.format("1.%d.0", i);
            markdown.append(String.format("## %s - %s\n\n### Added\n\n- Thing %d\n\n", version, date, i));
            expectedDates.put(version, Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            date = date.plusDays(DAYS_BETWEEN_RELEASES);
        }
        return new SyntheticChangelog(markdown.toString(), expectedDates);
    }

    /**
     * @return the changelog's Markdown text
     */
    String getMarkdown() {
        return markdown;
    }

    /**
     * @return the release date of each entry, keyed by version, in the order the entries were written
     */
    Map<String, Date> getExpectedDates() {
        return expectedDates;
    }
}
