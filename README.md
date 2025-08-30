# String Processor

A Java Maven project to process strings according to specific rules for removing or replacing consecutive identical characters.

## Project Structure

```
├── pom.xml                   # Maven configuration file
├── README.md                 # Project documentation
├── src/main/java/com/stringprocessor/  # Main source code
│   ├── StringProcessorStrategy.java        # Strategy interface
│   ├── RemoveConsecutiveDuplicatesStrategy.java  # Stage 1 implementation
│   ├── ReplaceWithPreviousCharacterStrategy.java  # Stage 2 implementation
│   ├── StringProcessor.java  # Main processor class
│   └── Main.java             # Demo application
└── src/test/java/com/stringprocessor/  # Test code
    └── StringProcessorTest.java  # Unit tests
```

## Requirements

- Java 11 or higher
- Maven 3.6.0 or higher

## Features

This project implements two string processing strategies:

### Stage 1: Remove Consecutive Duplicates
Removes sequences of 3 or more consecutive identical characters from a string, repeating until no more sequences exist.

Example:
- Input: `aabcccbbad`
- Output: `d`

### Stage 2: Replace with Previous Character
Replaces sequences of 3 or more consecutive identical characters with a single character that comes before it alphabetically, repeating until no more sequences exist.

Example:
- Input: `abcccbad`
- Output: `zd`

## Design Pattern

The project uses the **Strategy Design Pattern** to allow switching between different string processing algorithms. This provides:
- Flexibility to add new processing strategies
- Encapsulation of different algorithms
- Easy switching between strategies at runtime

## Building the Project

```bash
mvn clean package
```

## Running the Demo Application

```bash
java -cp target/string-processor-1.0.0.jar com.stringprocessor.Main
```

## Running Tests

```bash
mvn test
```

## Java Features Used

- Java 11 compatibility
- Strategy design pattern
- JUnit 5 for testing (including parameterized tests)
- Maven build system
- Object-oriented design principles