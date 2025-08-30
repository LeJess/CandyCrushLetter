package com.stringprocessor;

/**
 * Main class for processing strings using different strategies.
 * Uses the Strategy design pattern to allow switching between different processing algorithms.
 */
public class StringProcessor {
    private StringProcessorStrategy strategy;
    
    /**
     * Constructor with a specific strategy
     * @param strategy the string processing strategy to use
     */
    public StringProcessor(StringProcessorStrategy strategy) {
        this.strategy = strategy;
    }
    
    /**
     * Sets a new processing strategy
     * @param strategy the new string processing strategy to use
     */
    public void setStrategy(StringProcessorStrategy strategy) {
        this.strategy = strategy;
    }
    
    /**
     * Processes the input string using the current strategy
     * @param input the input string to process
     * @return the processed string
     */
    public String process(String input) {
        if (strategy == null) {
            throw new IllegalStateException("No processing strategy set");
        }
        return strategy.process(input);
    }
    
    /**
     * Factory method to create a processor with the RemoveConsecutiveDuplicatesStrategy (Stage 1)
     * @return a new StringProcessor with Stage 1 strategy
     */
    public static StringProcessor createStage1Processor() {
        return new StringProcessor(new RemoveConsecutiveDuplicatesStrategy());
    }
    
    /**
     * Factory method to create a processor with the ReplaceWithPreviousCharacterStrategy (Stage 2)
     * @return a new StringProcessor with Stage 2 strategy
     */
    public static StringProcessor createStage2Processor() {
        return new StringProcessor(new ReplaceWithPreviousCharacterStrategy());
    }
}