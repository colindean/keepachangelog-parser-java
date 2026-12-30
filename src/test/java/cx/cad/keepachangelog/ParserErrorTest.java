package cx.cad.keepachangelog;

import com.vladsch.flexmark.ast.Heading;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;
import cx.cad.keepachangelog.internal.ChangelogExtractor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ParserErrorTest {
    @Test
    public void missingHeaderExceptionIsThrownByParser() {
        assertThrows(MissingHeaderException.class,
                () -> new ChangelogParser().parse("A changelog without a heading"));
    }

    @Test
    public void malformedChangelogExceptionIsThrownByParser() {
        assertThrows(MalformedChangelogException.class,
                () -> new ChangelogParser().parse(
                        "# Changelog\n\n## 1.0.0 - not-a-date\n"));
    }

    @Test
    public void invalidExtractorNodeIsRejected() {
        Node heading = Parser.builder().build().parse("## 1.0.0").getFirstChild();

        assertInstanceOf(Heading.class, heading);
        assertThrows(IllegalArgumentException.class,
                () -> ChangelogExtractor.withDocumentNode(heading));
    }
}
