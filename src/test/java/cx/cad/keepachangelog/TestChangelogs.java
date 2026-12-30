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

import java.io.File;
import java.util.Arrays;

import static cx.cad.keepachangelog.internal.FileTools.listToPath;
import static cx.cad.keepachangelog.internal.FileTools.readFile;

public class TestChangelogs {
    private static final String RESOURCES_DIRECTORY = listToPath(Arrays.asList("src", "test", "resources"));
    public static final String BASIC = readTestFile("CHANGELOG-basic.md");
    public static final String UNRELEASED = readTestFile("CHANGELOG-withUnreleased.md");
    public static final String YANKED = readTestFile("CHANGELOG-withYanked.md");
    public static final String VERSIONS_IN_BRACKETS = readTestFile("CHANGELOG-versionsInBrackets.md");
    public static final String WEAK_SEMVER = readTestFile("CHANGELOG-weakSemVer.md");
    public static final String COMMON = readTestFile("CHANGELOG-common.md");
    public static final String SECTIONS_WITHOUT_LISTS = readTestFile("CHANGELOG-sectionsWithoutLists.md");
    public static final String FORMATTED_ITEMS = readTestFile("CHANGELOG-formattedItems.md");
    public static final String CUSTOM_SECTIONS = readTestFile("CHANGELOG-customSections.md");

    private static String readTestFile(String testFileName) {
        return readFile(getTestFile(testFileName));
    }

    public static File getTestFile(String testFileName) {
        String filename = listToPath(Arrays.asList(RESOURCES_DIRECTORY, testFileName));
        return new File(filename);
    }
}
