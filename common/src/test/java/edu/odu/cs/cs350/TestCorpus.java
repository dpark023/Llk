package edu.odu.cs.cs350;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestCorpus {

    private Corpus corpus;

    @BeforeEach
    public void setUp() {
        corpus = new Corpus();
    }

    @Test
    public void testCorpusObjectCreation() {
        assertNotNull(corpus, "Corpus object should be created successfully");
    }

    @Test
    public void testAddDocument() {
        Document doc = new Document("example.txt");
        corpus.addDocument(doc);
        assertTrue(corpus.getDocuments().contains(doc), "Corpus should contain the added document");
    }

    @Test
    public void testEmptyCorpus() {
        assertEquals(0, corpus.getDocuments().size(), "New Corpus should have zero documents.");
    }
}
