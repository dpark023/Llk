package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import org.junit.jupiter.api.*;

public class TestWord {

    @Test
    void testWordConstructor() {
        String testWord = "engineering";
        Word word = new Word(testWord);
        assertThat(word.getWord(), is("engineering"));
        assertThat(word.getCount(), is(1));
    }

    @Test
    void testIncrementCount() {
        Word word = new Word("science");
        assertThat(word.getCount(), is(1));
        word.incrementCount();
        assertThat(word.getCount(), is(2));
    }
}
