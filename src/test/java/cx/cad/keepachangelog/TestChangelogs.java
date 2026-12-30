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

public class TestChangelogs {
    public static final TestChangelog BASIC = TestChangelog.fromResource("CHANGELOG-basic.md");
    public static final TestChangelog UNRELEASED = TestChangelog.fromResource("CHANGELOG-withUnreleased.md");
    public static final TestChangelog YANKED = TestChangelog.fromResource("CHANGELOG-withYanked.md");
    public static final TestChangelog VERSIONS_IN_BRACKETS = TestChangelog.fromResource("CHANGELOG-versionsInBrackets.md");
    public static final TestChangelog WEAK_SEMVER = TestChangelog.fromResource("CHANGELOG-weakSemVer.md");
    public static final TestChangelog COMMON = TestChangelog.fromResource("CHANGELOG-common.md");
    public static final TestChangelog SECTIONS_WITHOUT_LISTS = TestChangelog.fromResource("CHANGELOG-sectionsWithoutLists.md");
    public static final TestChangelog FORMATTED_ITEMS = TestChangelog.fromResource("CHANGELOG-formattedItems.md");
    public static final TestChangelog CUSTOM_SECTIONS = TestChangelog.fromResource("CHANGELOG-customSections.md");
}
