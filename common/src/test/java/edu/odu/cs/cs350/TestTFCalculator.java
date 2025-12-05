package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTFCalculator {

    private Document doc;

    @BeforeEach
    void setUp() {
        doc = new Document("testDoc");

        // apple = 2, banana = 3, cherry = 5
        doc.addWord("apple");
        doc.addWord("apple");
        doc.addWord("banana");
        doc.addWord("banana");
        doc.addWord("banana");
        doc.addWord("cherry");
        doc.addWord("cherry");
        doc.addWord("cherry");
        doc.addWord("cherry");
        doc.addWord("cherry");
    }

    @Test
    void testComputeTF() {
        Map<String, Double> tfMap = TFCalculator.computeTF(doc);

        int totalWords = doc.getTotalWordCount(); // 10

        // Manually calculate expected TF
        double expectedTFApple = 2.0 / totalWords; // 0.2
        double expectedTFBanana = 3.0 / totalWords; // 0.3
        double expectedTFCherry = 5.0 / totalWords; // 0.5

        assertThat(tfMap.get("apple"), closeTo(expectedTFApple, 0.0001));
        assertThat(tfMap.get("banana"), closeTo(expectedTFBanana, 0.0001));
        assertThat(tfMap.get("cherry"), closeTo(expectedTFCherry, 0.0001));
    }

    @Test
    void testEmptyDocument() {
        Document emptyDoc = new Document("empty");
        Map<String, Double> tfMap = TFCalculator.computeTF(emptyDoc);

        // An empty document should produce an empty TF map
        assertThat(tfMap.size(), equalTo(0));
    }
}
