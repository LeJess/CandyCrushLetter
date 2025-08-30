package com.stringprocessor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import org.junit.jupiter.api.Assertions;

public class StringProcessorTest {
    
    private StringProcessor stage1Processor;
    private StringProcessor stage2Processor;
    
    @BeforeEach
    void setUp() {
        stage1Processor = StringProcessor.createStage1Processor();
        stage2Processor = StringProcessor.createStage2Processor();
    }
    
    // Test cases for Stage 1 - Remove consecutive duplicates
    @Test
    void testStage1Example() {
        String input = "aabcccbbad";
        String expected = "d";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1NoConsecutiveDuplicates() {
        String input = "abcdefg";
        String expected = "abcdefg";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1TwoConsecutiveDuplicates() {
        String input = "aabbcc";
        String expected = "aabbcc";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1ExactlyThreeConsecutiveDuplicates() {
        String input = "aaabbbccc";
        String expected = "";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1MoreThanThreeConsecutiveDuplicates() {
        String input = "aaaa";
        String expected = "";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1ComplexCase() {
        String input = "aabbccccddeeffgg";
        String expected = "aabbddeeffgg";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1NullInput() {
        String actual = stage1Processor.process(null);
        Assertions.assertNull(actual);
    }
    
    @Test
    void testStage1EmptyInput() {
        String input = "";
        String expected = "";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage1SingleCharacter() {
        String input = "a";
        String expected = "a";
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    // Test cases for Stage 2 - Replace with previous character
    @Test
    void testStage2Example() {
        String input = "abcccbad";
        String expected = "zd";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2NoConsecutiveDuplicates() {
        String input = "abcdefg";
        String expected = "abcdefg";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2TwoConsecutiveDuplicates() {
        String input = "aabbcc";
        String expected = "aabbcc";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2ExactlyThreeConsecutiveDuplicates() {
        String input = "ccc";
        String expected = "b";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2MoreThanThreeConsecutiveDuplicates() {
        String input = "bbbb";
        String expected = "a";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2ComplexCase() {
        String input = "aaabbbcccc";
        String expected = "zab";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2ACharacter() {
        String input = "aaa";
        String expected = "z";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    void testStage2NullInput() {
        String actual = stage2Processor.process(null);
        Assertions.assertNull(actual);
    }
    
    @Test
    void testStage2EmptyInput() {
        String input = "";
        String expected = "";
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    // Parameterized tests for Stage 1
    @ParameterizedTest
    @CsvSource({
        "aabcccbbad, d",
        "aabbccddd, aabbcc",
        "abc, abc"
    })
    void testStage1Parameterized(String input, String expected) {
        String actual = stage1Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
    
    // Parameterized tests for Stage 2
    @ParameterizedTest
    @CsvSource({
        "abcccbad, zd",
        "bbb, a",
        "dddaaabbb, cza"
    })
    void testStage2Parameterized(String input, String expected) {
        String actual = stage2Processor.process(input);
        Assertions.assertEquals(expected, actual);
    }
}