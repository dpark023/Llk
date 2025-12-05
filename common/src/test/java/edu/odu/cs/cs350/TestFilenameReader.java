package edu.odu.cs.cs350;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

public class TestFilenameReader {

    private File tempTxt;
    private File tempPdf;

    @BeforeEach
    void setup() throws IOException {
        // Create temporary test files
        tempTxt = File.createTempFile("exampleTxt", ".txt");
        tempTxt.deleteOnExit();

        tempPdf = File.createTempFile("examplePdf", ".pdf");
        tempPdf.deleteOnExit();
    }

    @Test
    void testValidTxtFileReturnsFileName() throws Exception {
        String result = FilenameReader.getFilename(tempTxt.getAbsolutePath());
        assertEquals(tempTxt.getName(), result, "Should return the .txt filename");
    }

    @Test
    void testValidPdfFileReturnsFileName() throws Exception {
        String result = FilenameReader.getFilename(tempPdf.getAbsolutePath());
        assertEquals(tempPdf.getName(), result, "Should return the .pdf filename");
    }

    @Test
    void testNonExistentFileThrowsException() {
        String badPath = "notHere/ghostFile.txt";
        assertThrows(FileNotFoundException.class, () ->
            FilenameReader.getFilename(badPath)
        );
    }

}