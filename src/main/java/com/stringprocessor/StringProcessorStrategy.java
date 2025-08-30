package com.stringprocessor;

/**
 * Strategy interface for string processing operations.
 * Defines the method to process a string according to specific rules.
 */
public interface StringProcessorStrategy {
    /**
     * Processes the input string according to specific rules
     * @param input the input string to process
     * @return the processed string
     */
    String process(String input);
}