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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * A {@link ChangelogEntry} contains at least one ChangelogSection describing
 * some change made to the software inside the release that the entry describes.
 */
public class ChangelogSection implements Comparable<ChangelogSection> {
    private String name;
    private List<String> items = new ArrayList<>();
    private static List<String> ordering = Arrays.asList("Added", "Changed", "Deprecated", "Removed", "Fixed", "Security");

    /**
     * Creates a new ChangelogSection.
     *
     * Names should be one of:
     *
     *     "Added", "Changed", "Deprecated", "Removed", "Fixed", or "Security"
     *
     * @param name the name of the section
     * @param items descriptions of things that changed about the program in this version
     */
    public ChangelogSection(String name, List<String> items) {
        this.name = name;
        this.items.addAll(items);
    }

    /**
     * @return the name of the section
     */
    public String getName() {
        return name;
    }
    /**
     * @return the items in the section
     */
    public List<String> getItems() {
        return items;
    }

    private Integer nameOrder() {
        int position = ordering.indexOf(getName());
        if(position == -1) {
            return 99;
        } else {
            return position;
        }
    }

    /**
     * Compares two sections. Sections are most likely ordered by the
     * recommended name order provided in the constructor docs. Any section not
     * in that list will follow those that are, in alphabetical order.
     *
     * @param other the other section
     * @return a negative integer if this section precedes the other section,
     * zero if they have the same name, or a positive integer if this section
     * follows the other section
     */
    @Override
    public int compareTo(ChangelogSection other) {
        int byPosition = nameOrder().compareTo(other.nameOrder());
        return byPosition != 0 ? byPosition : getName().compareTo(other.getName());
    }

    /**
     * Test exact equality.
     *
     * Consumers needing ordering are expected to use compareTo().
     *
     * @param o the other section
     * @return true if exactly matching, false if not
     *
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChangelogSection that = (ChangelogSection) o;
        return Objects.equals(name, that.name) && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, items);
    }
}
