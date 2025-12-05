package edu.odu.cs.cs350;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
/**
 * Test class for DocumentIdentifier.
 */
public class TestDocumentIdentifier {
    /**
     * Test PDF file
     */
    @Test
    public void testIdentifyPdf() {
        File pdfFile = new File("sample.pdf");
        DocumentIdentifier.DocumentType type = DocumentIdentifier.identify(pdfFile);
        assertThat(type, is(DocumentIdentifier.DocumentType.PDF));
        assertThat(type, is(not(DocumentIdentifier.DocumentType.ASCII_TEXT)));
    }

    /**
     * Test TXT file
     */
    @Test
    public void testIdentifyTxt() {
        File txtFile = new File("sample.txt");
        DocumentIdentifier.DocumentType type = DocumentIdentifier.identify(txtFile);
        assertThat(type, is(DocumentIdentifier.DocumentType.ASCII_TEXT));
        assertThat(type, is(not(DocumentIdentifier.DocumentType.PDF)));
    }

    /**
     * Test isAscii method
     */
    @Test
    public void testIsAscii() {
        File asciiFile = new File(getClass().getClassLoader().getResource("example.txt").getFile());
        assertTrue(DocumentIdentifier.isTextDocument(asciiFile));
        File nonAsciiFile = new File(getClass().getClassLoader().getResource("example.pdf").getFile());
        assertFalse(DocumentIdentifier.isTextDocument(nonAsciiFile));
    }
}
