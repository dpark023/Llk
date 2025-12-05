package edu.odu.cs.cs350;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestFileProcessor {

    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;
    private ByteArrayOutputStream outContent;
    private ByteArrayOutputStream errContent;

    private String resourcePath(String filename) {
        return "src/test/resources/" + filename;
    }

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        errContent = new ByteArrayOutputStream();

        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    
    @Test
    void testNoArgumentsPrintsUsageMessage() {
        FileProcessor.main(new String[]{});

        String errOutput = errContent.toString();
        assertTrue(errOutput.contains("Usage: java FileProcessor"),
                "Should print usage instructions when no arguments are provided.");
    }


    @Test
    void testValidFiles() {
        String file1 = resourcePath("example.txt");
        String file2 = resourcePath("example.pdf");
        String file3 = resourcePath("example2.pdf");
        String file4 = resourcePath("textbook.pdf");



        // Ensure the test files actually exist
        assertTrue(new File(file1).exists(), "example.txt is missing in test/resources");
        assertTrue(new File(file2).exists(), "example.pdf is missing in test/resources");
        assertTrue(new File(file3).exists(), "example2.pdf is missing in test/resources");
        assertTrue(new File(file4).exists(), "textbook.pdf is missing in test/resources");

        FileProcessor.main(new String[]{file1, file2, file3, file4});

        String output = outContent.toString();

        assertTrue(output.contains("Processed:"), "Program should print 'Processed:' message");
        assertTrue(output.contains("example.txt"));
        assertTrue(output.contains("example.pdf"));
        assertTrue(output.contains("example2.pdf"));
        assertTrue(output.contains("textbook.pdf"));
        assertTrue(output.contains("Corpus processing complete"), "Program should complete pipeline");
    }

    @Test
    void testInvalidFileIsSkipped() {
        FileProcessor.main(new String[]{"fake_file_1234.txt"});

        String errOutput = errContent.toString();
        assertTrue(errOutput.contains("Skipping invalid or unreadable file"),
                "Invalid file should be skipped.");
    }

    @Test
    void testTFIDFHeadersAppear() {
        String file1 = resourcePath("example.txt");
        String file2 = resourcePath("example.pdf");
        String file3 = resourcePath("example2.pdf");
        String file4 = resourcePath("textbook.pdf");

        FileProcessor.main(new String[]{file1, file2, file3, file4});

        String output = outContent.toString();

        assertTrue(output.contains("=== TF-IDF for example.txt ==="),
            "TF-IDF header missing for example.txt");
        assertTrue(output.contains("=== TF-IDF for example.pdf ==="),
            "TF-IDF header missing for example.pdf");
        assertTrue(output.contains("=== TF-IDF for example2.pdf ==="),
            "TF-IDF header missing for example2.pdf");
        assertTrue(output.contains("=== TF-IDF for textbook.pdf ==="),
            "TF-IDF header missing for textbook.pdf");
    }

    @Test
    void testValidAndInvalidFilesTogether() {
        String file1 = resourcePath("example.txt");

        FileProcessor.main(new String[]{file1, "fake_file_abc.txt"});

        String output = outContent.toString();
        String errOutput = errContent.toString();

        assertTrue(output.contains("Processed:"), "Valid file should still be processed");
        assertTrue(errOutput.contains("Skipping invalid or unreadable file"),
                "Invalid file should still be reported");
    }
}
