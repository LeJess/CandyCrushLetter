package com.stringprocessor;

/**
 * Main class to demonstrate the string processing functionality.
 * This class provides examples of both Stage 1 and Stage 2 processing.
 */
public class Main {
    
    public static void main(String[] args) {
        // Test Stage 1 processing
        StringProcessor stage1Processor = StringProcessor.createStage1Processor();
        String input1 = "aabcccbbad";
        String result1 = stage1Processor.process(input1);
        
        System.out.println("=== Stage 1 Processing ===");
        System.out.println("Input:  " + input1);
        System.out.println("Output: " + result1);
        System.out.println();
        
        // Test Stage 2 processing
        StringProcessor stage2Processor = StringProcessor.createStage2Processor();
        String input2 = "abcccbad";
        String result2 = stage2Processor.process(input2);
        
        System.out.println("=== Stage 2 Processing ===");
        System.out.println("Input:  " + input2);
        System.out.println("Output: " + result2);
        System.out.println();
        
        // Additional test cases
        System.out.println("=== Additional Test Cases ===");
        
        // Stage 1 additional tests
        System.out.println("Stage 1 - Input: 'aaaa' -> Output: '" + stage1Processor.process("aaaa") + "'");
        System.out.println("Stage 1 - Input: 'aabbcc' -> Output: '" + stage1Processor.process("aabbcc") + "'");
        System.out.println("Stage 1 - Input: 'aabbccdddde' -> Output: '" + stage1Processor.process("aabbccdddde") + "'");
        
        // Stage 2 additional tests
        System.out.println("Stage 2 - Input: 'aaaa' -> Output: '" + stage2Processor.process("aaaa") + "'");
        System.out.println("Stage 2 - Input: 'aabbccc' -> Output: '" + stage2Processor.process("aabbccc") + "'");
        System.out.println("Stage 2 - Input: 'dddaaabbb' -> Output: '" + stage2Processor.process("dddaaabbb") + "'");
    }
}