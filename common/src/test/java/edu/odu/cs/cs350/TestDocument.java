package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.anEmptyMap;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.sameInstance;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestDocument {

    private Document testDoc;

    @BeforeEach
    void setUp() {
        String name = "testDocument";

        testDoc = new Document(name);

        for (int i = 0; i < 3; i++) {
            testDoc.addWord("apple");
        }

        for (int i = 0; i < 5; i++) {
            testDoc.addWord("banana");
        }

        for (int i = 0; i < 7; i++) {
            testDoc.addWord("cherry");
        }
    }

    @Test
    void testConstructor() {
        Document newDoc = new Document("newDocument");

        assertThat(newDoc.getWords(), is(notNullValue()));

        assertThat(newDoc.getName(), equalTo("newDocument"));
        assertThat(newDoc.getTotalWordCount(), equalTo(0));
        assertThat(newDoc.getWords(), is(anEmptyMap()));

        Document anotherDoc = new Document("another");
        assertThat(newDoc.getWords(), is(not(sameInstance(anotherDoc.getWords()))));

        newDoc.addWord("apple");
        assertThat(newDoc.getTotalWordCount(), equalTo(1));
        assertThat(newDoc.getWords().containsKey("apple"), is(true));
    }

    @Test
    void testGetName() {
        String name = testDoc.getName();

        assertThat(name, is(notNullValue()));
        assertThat(name.isEmpty(), is(false));

        assertThat(name, equalTo("testDocument"));
    }

    @Test
    void testAddWord() {
        testDoc.addWord("apple");
        assertThat(
                testDoc.getWords().get("apple").getCount(),
                equalTo(4));
        assertThat(
                testDoc.getWords().get("banana").getCount(),
                equalTo(5));
        assertThat(
                testDoc.getWords().get("cherry").getCount(),
                equalTo(7));

        testDoc.addWord("banana");
        assertThat(
                testDoc.getWords().get("apple").getCount(),
                equalTo(4));
        assertThat(
                testDoc.getWords().get("banana").getCount(),
                equalTo(6));
        assertThat(
                testDoc.getWords().get("cherry").getCount(),
                equalTo(7));

        testDoc.addWord("date");
        assertThat(
                testDoc.getWords().get("apple").getCount(),
                equalTo(4));
        assertThat(
                testDoc.getWords().get("banana").getCount(),
                equalTo(6));
        assertThat(
                testDoc.getWords().get("cherry").getCount(),
                equalTo(7));
        assertThat(
                testDoc.getWords().get("date").getCount(),
                equalTo(1));
        assertThat(testDoc.getWords().size(), equalTo(4));

        testDoc.addWord("");
        assertThat(testDoc.getWords().size(), equalTo(4));

        testDoc.addWord(null);
        assertThat(testDoc.getWords().size(), equalTo(4));

        testDoc.addWord("Apple");

        // Depends on whether Document should treat "Apple" same as "apple"

        assertThat(testDoc.getWords().containsKey("Apple"), is(true));

        assertThat(testDoc.getWords().get("apple").getCount(), equalTo(4));
    }

    @Test
    void testGetWords() {
        Map<String, Word> words = testDoc.getWords();

        assertThat(words.keySet(), containsInAnyOrder("apple", "banana", "cherry"));

        assertThat(words.get("apple").getCount(), equalTo(3));
        assertThat(words.get("banana").getCount(), equalTo(5));
        assertThat(words.get("cherry").getCount(), equalTo(7));

        assertThat(words.size(), equalTo(3));

        assertThat(words.get("apple"), notNullValue());
        assertThat(words.get("banana"), notNullValue());
        assertThat(words.get("cherry"), notNullValue());
    }

    @Test
    void testGetTotalWordCount() {
        int manualSum = testDoc.getWords().values().stream()
                .mapToInt(Word::getCount)
                .sum();
        assertThat(testDoc.getTotalWordCount(), equalTo(manualSum));

        assertThat(testDoc.getTotalWordCount(), equalTo(15));

        testDoc.addWord("apple"); // +1
        assertThat(testDoc.getTotalWordCount(), equalTo(16));

        testDoc.addWord("date");
        assertThat(testDoc.getTotalWordCount(), equalTo(17));

        Document emptyDoc = new Document("empty");
        assertThat(emptyDoc.getTotalWordCount(), equalTo(0));
    }
}
