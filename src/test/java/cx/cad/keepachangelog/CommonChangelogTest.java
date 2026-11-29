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

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class CommonChangelogTest {

    static ChangelogParser parser;
    static ChangelogData data;

    @BeforeClass
    static public void setup() {
        parser = new ChangelogParser();
        data = parser.parse(TestChangelogs.COMMON);
    }

    @Test
    public void test_parses_common_changelog() {
        Assert.assertEquals("Changelog", data.getProjectName());
    }

    @Test
    public void test_parser_gets_entry_version() {
        Iterator<ChangelogEntry> it = data.getEntries().iterator();
        Assert.assertTrue(it.hasNext());
        Assert.assertEquals("10.0.0", it.next().getVersion());
        Assert.assertEquals("9.0.0", it.next().getVersion());
    }

    // @Test
    // public void test_parser_gets_all_descs() {
    // Iterator<ChangelogEntry> it = data.getEntries().iterator();

    // it.forEachRemaining((entry) -> {
    // Assert.assertTrue(!entry.getDescription().isEmpty());
    // });
    // }
}
