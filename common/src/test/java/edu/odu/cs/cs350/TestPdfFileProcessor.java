package edu.odu.cs.cs350;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class TestPdfFileProcessor {

    /**
     * Test text extraction from a local PDF file.
     * 
     * @throws IOException
     */
    @Test
    public void testExtractFileText() throws IOException {


        Document result = pdfFileProcessor.processFile(new File(getClass().getClassLoader().getResource("example2.pdf").getFile()));

        boolean foundHandsOff = false;
        boolean foundAgileLowercase = false;
        Map<String, Word> words = result.getWords();
        // make sure not all punctuation was stripped
        if (words.containsKey("hands-off")) {
            foundHandsOff = true;
        }
        // make sure that capitalization was normalized
        if (words.containsKey("agile")) {
            foundAgileLowercase = true;
        }
        if (words.containsKey("the")) {
            fail("Stop word 'the' was not filtered out.");
        }

        assertTrue(foundHandsOff);
        assertTrue(foundAgileLowercase);
    }
}
