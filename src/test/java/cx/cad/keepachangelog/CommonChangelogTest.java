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

import java.util.Iterator;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@TestInstance(Lifecycle.PER_CLASS)
public class CommonChangelogTest {

    ChangelogParser parser;
    ChangelogData data;

    @BeforeAll
    public void setup() {
        parser = new ChangelogParser();
        data = parser.parse(TestChangelogs.COMMON);
    }

    @Test
    public void test_parses_common_changelog() {
        Assertions.assertEquals("Changelog", data.getProjectName());
    }

    @Test
    public void test_parser_gets_entry_version() {
        Iterator<ChangelogEntry> it = data.getEntries().iterator();
        Assertions.assertTrue(it.hasNext());
        Assertions.assertEquals("10.0.0", it.next().getVersion());
        Assertions.assertEquals("9.0.0", it.next().getVersion());
    }

    @ParameterizedTest(name = "{index}: {0}")
    @MethodSource("entries")
    public void test_parser_does_not_produce_empty_descriptions(ChangelogEntry entry) {
        Assertions.assertTrue(entry.getDescription() == null || !entry.getDescription().isEmpty());
    }

    @ParameterizedTest(name = "{index}: {0}")
    @MethodSource("entries")
    public void test_entries_have_sections_except_0_8_0(ChangelogEntry entry) {
        if (!"0.8.0".equals(entry.getVersion())) {
            Assertions.assertFalse(entry.getSections().isEmpty());
        }
    }

    @Test
    public void test_entry_0_8_0_has_no_sections() {
        ChangelogEntry entry = data.getEntryForVersion("0.8.0").orElseThrow();
        Assertions.assertTrue(entry.getSections().isEmpty());
    }

    Stream<Arguments> entries() {
        return data.getEntries().stream()
                .map(entry -> Arguments.arguments(Named.named(entry.getVersion(), entry)));
    }
}
