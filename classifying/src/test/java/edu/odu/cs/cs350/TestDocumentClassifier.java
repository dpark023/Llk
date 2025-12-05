package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Test class for ACMClassifier
 */
public class TestDocumentClassifier {
    /**
     * Test the createExampleCorpus method of ACMClassifier
     */
    @Test
    public void testCreateExampleCorpus() {
        String pdfFilePath = (getClass().getClassLoader().getResource("example2.pdf").getFile());
        String txtFilePath = (getClass().getClassLoader().getResource("example.txt").getFile());
        String[] testFiles = { pdfFilePath, txtFilePath };
        Corpus corpus = new Corpus();
        try {
            corpus = DocumentClassifier.createExampleCorpus(testFiles);
        } catch (Exception e) {
            Assertions.fail("IOException thrown during corpus creation: " + e.getMessage());
        }
        assertThat(corpus.getDocuments().size(), is(2));
        assertThat(corpus.getDocuments().get(0).getName(), is("example2.pdf"));
        assertThat(corpus.getDocuments().get(1).getName(), is("example.txt"));

    }

    @Test
    void testLogError() throws Exception {
        // Create a test exception
        Exception testException = new RuntimeException("Test exception");

        // Use reflection to access private static method
        Method logErrorMethod = DocumentClassifier.class.getDeclaredMethod("logError", Exception.class);
        logErrorMethod.setAccessible(true); // allows private access

        // Call the method
        logErrorMethod.invoke(null, testException);

        // Get the current timestamp format (match what the logger does)
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy_MM_dd_HH-mm-ss"));

        // Since exact second might differ, look for files starting with
        // "error_log_yyyy_MM_dd_HH-mm"
        File currentDir = new File(".");
        File[] matchingFiles = currentDir
                .listFiles((dir, name) -> name.startsWith("error_log_" + timestamp.substring(0, 14)));

        assertTrue(matchingFiles != null && matchingFiles.length > 0, "No log file created");

        // Read the contents of the log file
        String content = Files.readString(matchingFiles[0].toPath());
        assertTrue(content.contains("Test exception"), "Log file does not contain exception message");

        // Cleanup (optional)
        boolean deleted = matchingFiles[0].delete();

        if (!deleted) {
            throw new Exception("Failed to delete test log file: " + matchingFiles[0].getName());
        }
    }

    @Test
    void testPdfClassification() throws Exception {

        // 1. Direct file path — no URL, no classloader
        File pdfFile = new File("src/test/resources/a11-voronenko.pdf");
        assertTrue(pdfFile.exists(), "Test PDF not found at " + pdfFile.getAbsolutePath());

        // 2. Build Document from PDF
        Document doc = pdfFileProcessor.processFile(pdfFile);
        assertNotNull(doc);

        // 3. Put into corpus
        Corpus corpus = new Corpus();
        corpus.addDocument(doc);

        // 4. Capture output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            // 5. Classify
            DocumentClassifier.classifyAndPrint(corpus);
        } finally {
            System.setOut(originalOut);
        }

        // 6. Check classifier printed a category
        String printed = output.toString();
        assertTrue(
                printed.contains("Predicted ACM Category"),
                "Expected classification output, but got:\n" + printed);
    }
}
