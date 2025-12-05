package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import org.junit.jupiter.api.*;

import java.nio.file.*;

public class TestTxtFileProcessor {

    @Test
    void testConstructorStoresGivenPath() {
        String path = "test/resources/example.txt";
        txtFileProcessor p = new txtFileProcessor(path);

        assertThat(p.getFilePath(), is(path));
    }

    @Test
    void testProcessFileWithInvalidPath() {
        Path invalidPath = Paths.get("src", "test", "resources", "invalid.txt");
        txtFileProcessor p = new txtFileProcessor(invalidPath.toString());
        Document doc = p.processFile();
        assertThat(doc, is(nullValue()));
    }

    @Test
    void testProcessFileWithValidFile() {
        Path path = Paths.get("src", "test", "resources", "example.txt");
        txtFileProcessor p = new txtFileProcessor(path.toString());
        Document doc = p.processFile();

        assertThat(doc, is(notNullValue()));
        assertThat(doc.getName(), is("example.txt"));

        assertThat(doc.getWords(), hasKey("lorem"));
        assertThat(doc.getWords().get("lorem").getCount(), greaterThan(0));
        assertThat(doc.getWords(), hasKey("gravida"));
        assertThat(doc.getWords().get("gravida").getCount(), greaterThan(0));
        assertThat(doc.getWords(), hasKey("fun-loving"));
        assertThat(doc.getWords().get("fun-loving").getCount(), equalTo(1));
        assertThat(doc.getWords(), hasKey("rockin'"));
        assertThat(doc.getWords().get("rockin'").getCount(), equalTo(1));
        assertThat(doc.getWords(), hasKey("1985"));
        assertThat(doc.getWords().get("1985").getCount(), equalTo(1));
        assertThat(doc.getWords(), hasKey("poorly-suited"));
        assertThat(doc.getWords().get("poorly-suited").getCount(), equalTo(1));

        assertThat(doc.getWords(), not(hasKey("in")));
        assertThat(doc.getWords(), not(hasKey("at")));
        assertThat(doc.getWords(), not(hasKey("a")));

        int sum = doc.getWords().values().stream().mapToInt(Word::getCount).sum();
        assertThat(doc.getTotalWordCount(), is(sum));
    }
}
