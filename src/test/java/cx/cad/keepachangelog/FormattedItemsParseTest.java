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

public class FormattedItemsParseTest {

    static ChangelogParser parser;
    static ChangelogData data;

    @BeforeAll
    static public void setup() {
        parser = new ChangelogParser();
        data = parser.parse(TestChangelogs.FORMATTED_ITEMS.readFile());
    }

    @Test
    public void test_parser_keeps_inline_formatting_in_items() {
        ChangelogSection section = data.getEntryForVersion("1.1.0").get().getSections().first();
        assertEquals("Changed", section.getName());
        assertEquals(Arrays.asList(
                "Plain text",
                "Rename `foo` to `bar` in the *public* API",
                "`baz` no longer returns null",
                "**Breaking:** drop Java 8",
                "[Use the new endpoint](https://example.com/1)",
                "See <https://example.com/2> for details"), section.getItems());
    }

    @Test
    public void test_parser_gets_whole_first_paragraph_of_items() {
        ChangelogSection section = data.getEntryForVersion("1.1.0").get().getSections().last();
        assertEquals("Fixed", section.getName());
        assertEquals(Arrays.asList(
                "A change that is described\non two lines",
                "A parent change",
                "Escaped *stars* & entities"), section.getItems());
    }

    @Test
    public void test_parser_skips_items_without_text() {
        ChangelogSection section = data.getEntryForVersion("1.0.0").get().getSections().first();
        assertEquals("Added", section.getName());
        assertEquals(Collections.singletonList("First change"), section.getItems());
    }
}
