package edu.odu.cs.cs350;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestWordFilter {
    /** Test the WordFilter class with some example words*/
    @Test
    public void testFilter() {

        // regular stop word
        assertTrue(WordFilter.contains("his"));
        // uppercase stop word
        assertTrue(WordFilter.contains("THE"));
        // not a stop word
        assertFalse(WordFilter.contains("fox"));
    }
}
