package edu.odu.cs.cs350;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import weka.core.Attribute;
import weka.core.Instances;
import weka.filters.unsupervised.attribute.StringToWordVector;

/**
 * Unit tests for ACMTrainingSetBuilder.
 */
public class TestACMTrainingSetBuilder {
 
    /**
     * Test getting training documents from Maven repository.
     */
    @Test
    public void testGetDocumentListing() throws IOException{
        List<String> docList = ACMTrainingSetBuilder.getDocumentListing();
        assertThat(docList.size(), is(1399));
        assertTrue(docList.contains("Applied_computing/p185-chan.pdf"));
        assertTrue(docList.contains("Theory_of_computation/p267-kuhn.pdf"));
        assertTrue(docList.contains("Information_systems/p3-rowe.pdf"));
        assertTrue(docList.contains("Data/p519-weiss.pdf"));
    }
    
    /**
     * Test getting ACM categories from Maven directory listing.
     */
    @Test
    public void testGetACMClasses() throws IOException{
        List<String> docList = ACMTrainingSetBuilder.getDocumentListing();
        List<String> classList = ACMTrainingSetBuilder.getACMClasses(docList);
        assertThat(classList.size(), is(11));
        assertTrue(classList.contains("Applied_computing"));
        assertTrue(classList.contains("Data"));
        assertTrue(classList.contains("Information_systems"));
        assertTrue(classList.contains("Theory_of_computation"));
        assertTrue(classList.contains("Computer_systems_organization"));
        assertTrue(classList.contains("Computing_and_methodologies"));
        assertTrue(classList.contains("General_and_reference"));
        assertTrue(classList.contains("Hardware"));
        assertTrue(classList.contains("Mathematics_of_computing"));
        assertTrue(classList.contains("Social_and_professional_topics"));
        assertTrue(classList.contains("Software_and_its_engineering"));   
    }

    /**
     * Test building the StringToWordVector filter for training.
     */
    @Test
    public void testBuildTrainingFilter() throws Exception{
        List<String> docList = ACMTrainingSetBuilder.getDocumentListing();
        List<String> classList = ACMTrainingSetBuilder.getACMClasses(docList);

        // Build raw Instances with a string `text` attribute and nominal `class`
        ArrayList<Attribute> rawAttrs = new ArrayList<>();
        Attribute textAttr = new Attribute("text", (List<String>) null);
        Attribute classAttr = new Attribute("class", classList);
        rawAttrs.add(textAttr);
        rawAttrs.add(classAttr);

        Instances raw = new Instances("ACMDocsRaw", rawAttrs, docList.size());
        raw.setClassIndex(1);

        StringToWordVector stwv = ACMTrainingSetBuilder.buildTrainingFilter(raw);
        assertThat(stwv.getWordsToKeep(), is(5000));
        assertThat(stwv.getMinTermFreq(), is(1));
    }
}
