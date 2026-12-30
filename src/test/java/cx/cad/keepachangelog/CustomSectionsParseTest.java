package cx.cad.keepachangelog;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class CustomSectionsParseTest {

    static ChangelogEntry entry;

    @BeforeAll
    static public void setup() {
        ChangelogData data = new ChangelogParser().parse(TestChangelogs.CUSTOM_SECTIONS.readFile());
        entry = data.getEntryForVersion("1.0.0").get();
    }

    @Test
    public void test_parser_gets_all_custom_sections_after_recommended_ones() {
        assertEquals(Arrays.asList("Added", "Fixed", "Dependencies", "Known issues"),
                entry.getSections().stream().map(ChangelogSection::getName).collect(Collectors.toList()));
    }

    @Test
    public void test_parser_gets_items_of_custom_section() {
        ChangelogSection section = entry.getSections().stream()
                .filter(s -> "Dependencies".equals(s.getName())).findFirst().get();
        assertEquals(Collections.singletonList("Updated a dependency"), section.getItems());
    }
}
