package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTFIDFCalculator {

    private Document doc1;
    private Document doc2;
    private Document doc3;

    private List<Document> corpus;

    @BeforeEach
    void setUp() {
        // doc1: apple=2, banana=1
        doc1 = new Document("doc1");
        doc1.addWord("apple");
        doc1.addWord("apple");
        doc1.addWord("banana");

        // doc2: apple=1, cherry=2
        doc2 = new Document("doc2");
        doc2.addWord("apple");
        doc2.addWord("cherry");
        doc2.addWord("cherry");

        // doc3: banana=2, cherry=1
        doc3 = new Document("doc3");
        doc3.addWord("banana");
        doc3.addWord("banana");
        doc3.addWord("cherry");

        corpus = List.of(doc1, doc2, doc3);
    }

    @Test
    void testComputeIDF() {
        Map<String, Double> idfMap = TFIDFCalculator.computeIDF(corpus);

        int totalDocs = corpus.size(); // 3

        // apple appears in doc1 and doc2 -> df=2
        double expectedAppleIDF = Math.log((double) totalDocs / 2);
        assertThat(idfMap.get("apple"), closeTo(expectedAppleIDF, 0.0001));

        // banana appears in doc1 and doc3 -> df=2
        double expectedBananaIDF = Math.log((double) totalDocs / 2);
        assertThat(idfMap.get("banana"), closeTo(expectedBananaIDF, 0.0001));

        // cherry appears in doc2 and doc3 -> df=2
        double expectedCherryIDF = Math.log((double) totalDocs / 2);
        assertThat(idfMap.get("cherry"), closeTo(expectedCherryIDF, 0.0001));
    }

    @Test
    void testComputeTFIDF() {
        Map<String, Double> idfMap = TFIDFCalculator.computeIDF(corpus);

        Map<String, Double> tfidfDoc1 = TFIDFCalculator.computeTFIDF(doc1, idfMap);

        // Compute TF for doc1 manually
        double totalWordsDoc1 = doc1.getTotalWordCount(); // 3
        double tfApple = 2 / totalWordsDoc1; // 2/3
        double tfBanana = 1 / totalWordsDoc1; // 1/3
        double tfidfApple = tfApple * idfMap.get("apple");
        double tfidfBanana = tfBanana * idfMap.get("banana");

        assertThat(tfidfDoc1.get("apple"), closeTo(tfidfApple, 0.0001));
        assertThat(tfidfDoc1.get("banana"), closeTo(tfidfBanana, 0.0001));
    }
}

