package edu.odu.cs.cs350;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Simple tests for the DocumentLength feature.
 * Checks that the method works with short and long PDFs.
 */
public class DocumentLengthTest {

    @Test
    void testValidPdfLength() {
        // this file should be under 50 pages
        File shortPdf = new File(getClass().getClassLoader().getResource("example.pdf").getFile());
        assertTrue(DocumentLength.isValidLength(shortPdf));
    }

    @Test
    void testInvalidPdfLength() {
        // this one should be 50+ pages (for testing only)
        File longPdf = new File(getClass().getClassLoader().getResource("textbook.pdf").getFile());
        assertFalse(DocumentLength.isValidLength(longPdf));
    }

    @Test
    void testMissingPdf() {
        // should return false if the file doesn't exist
        File missing = new File("src/test/resources/missing.pdf");
        assertFalse(DocumentLength.isValidLength(missing));
    }
}