import java.io.*;
import java.util.*;
import java.util.stream.*;

/**
 * WordFrequencyCounter.java
 *
 * Reads a large text file line-by-line using FileReader + BufferedReader,
 * counts word frequencies, and displays a sorted report.
 *
 * Key Classes Used:
 *   - FileReader      : Opens the file and reads raw characters
 *   - BufferedReader  : Wraps FileReader for efficient line-by-line reading
 *   - HashMap         : Stores word → count mappings
 */
public class WordFrequencyCounter {

    public static void main(String[] args) {

        // ── 1. Define the file path ───────────────────────────────────────────
        String filePath = "article.txt";   // Change to your file path

        // ── 2. Data structure to store word counts ────────────────────────────
        Map<String, Integer> wordCount = new HashMap<>();

        // ── 3. Counters for statistics ────────────────────────────────────────
        int totalLines = 0;
        int totalWords = 0;

        // ── 4. Read file using FileReader + BufferedReader ────────────────────
        //
        //    FileReader(filePath)
        //      └── Opens the file at the given path
        //      └── Reads raw characters (char by char internally)
        //      └── Uses the system's default character encoding
        //
        //    BufferedReader(fileReader)
        //      └── Wraps FileReader with an 8KB internal buffer
        //      └── readLine() reads one complete line at a time
        //      └── Returns null when end of file is reached
        //
        System.out.println("=".repeat(55));
        System.out.println("        WORD FREQUENCY COUNTER");
        System.out.println("=".repeat(55));
        System.out.println("Reading file: " + filePath);
        System.out.println();

        try (
            FileReader fileReader     = new FileReader(filePath);     // Step A
            BufferedReader buffReader = new BufferedReader(fileReader) // Step B
        ) {
            String line;

            // ── 5. Loop: read one line at a time ──────────────────────────────
            //    readLine() returns:
            //      - The line content (without the newline character)
            //      - null  →  end of file reached
            while ((line = buffReader.readLine()) != null) {  // Step C

                totalLines++;

                // ── 6. Clean and split the line into words ────────────────────
                //    toLowerCase()   → "Hello" and "hello" are the same word
                //    replaceAll(...) → removes all non-letter characters
                //    trim()          → removes leading/trailing whitespace
                //    split("\\s+")   → splits on any whitespace (space/tab)
                String cleaned = line.toLowerCase()
                                     .replaceAll("[^a-z\\s]", "")
                                     .trim();

                if (cleaned.isEmpty()) continue;   // skip blank lines

                String[] words = cleaned.split("\\s+");

                // ── 7. Update the frequency map ───────────────────────────────
                for (String word : words) {
                    if (word.isEmpty()) continue;
                    totalWords++;
                    // getOrDefault returns current count, or 0 if new word
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("ERROR: File not found → " + filePath);
            System.err.println("Please make sure 'article.txt' exists.");
            System.err.println("Creating a sample file for demonstration...");
            createSampleFile(filePath);
            System.err.println("Sample file created! Please run again.");
            return;

        } catch (IOException e) {
            System.err.println("ERROR reading file: " + e.getMessage());
            return;
        }
        // try-with-resources automatically closes FileReader + BufferedReader here

        // ── 8. Display Statistics ─────────────────────────────────────────────
        System.out.println("FILE STATISTICS");
        System.out.println("-".repeat(55));
        System.out.printf("  Total Lines     : %,d%n", totalLines);
        System.out.printf("  Total Words     : %,d%n", totalWords);
        System.out.printf("  Unique Words    : %,d%n", wordCount.size());
        System.out.println();

        // ── 9. Sort by frequency (descending), then alphabetically ────────────
        List<Map.Entry<String, Integer>> sortedEntries = wordCount.entrySet()
                .stream()
                .sorted(
                    Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                             .thenComparing(Map.Entry.comparingByKey())
                )
                .collect(Collectors.toList());

        // ── 10. Print Top 20 Most Frequent Words ──────────────────────────────
        System.out.println("TOP 20 MOST FREQUENT WORDS");
        System.out.println("-".repeat(55));
        System.out.printf("  %-5s  %-20s  %s%n", "RANK", "WORD", "COUNT");
        System.out.println("  " + "-".repeat(40));

        int rank = 1;
        for (Map.Entry<String, Integer> entry : sortedEntries) {
            if (rank > 20) break;
            int count = entry.getValue();
            double percentage = (count * 100.0) / totalWords;
            String bar = "█".repeat(Math.min(count / 2, 20)); // visual bar

            System.out.printf("  %-5d  %-20s  %-6d (%.2f%%) %s%n",
                rank, entry.getKey(), count, percentage, bar);
            rank++;
        }

        // ── 11. Print All Words (alphabetically) ─────────────────────────────
        System.out.println();
        System.out.println("ALL WORDS (Alphabetical Order)");
        System.out.println("-".repeat(55));

        wordCount.entrySet()
                 .stream()
                 .sorted(Map.Entry.comparingByKey())
                 .forEach(e ->
                     System.out.printf("  %-25s → %d%n", e.getKey(), e.getValue())
                 );

        System.out.println();
        System.out.println("=".repeat(55));
        System.out.println("  Done! Analysis complete.");
        System.out.println("=".repeat(55));
    }

    // ── Helper: creates a sample article.txt for demonstration ───────────────
    static void createSampleFile(String path) {
        String content =
            "Java is a powerful and versatile programming language.\n" +
            "Java was designed to be platform-independent and object-oriented.\n" +
            "The Java Virtual Machine allows Java programs to run on any platform.\n" +
            "Java supports object-oriented programming through classes and objects.\n" +
            "Encapsulation, inheritance, and polymorphism are key Java OOP concepts.\n" +
            "Java has a rich standard library for file I/O, networking, and more.\n" +
            "BufferedReader and FileReader are used for reading files in Java.\n" +
            "FileReader opens a file and reads raw characters from it.\n" +
            "BufferedReader wraps FileReader to allow efficient line-by-line reading.\n" +
            "Reading files line by line is more memory efficient than reading all at once.\n" +
            "Java's HashMap is perfect for counting word frequencies in a file.\n" +
            "The try-with-resources statement ensures streams are closed automatically.\n" +
            "Java programs are first compiled to bytecode and then run by the JVM.\n" +
            "Learning Java opens doors to Android development and enterprise software.\n" +
            "Java is one of the most popular programming languages in the world.\n";

        try (FileWriter fw = new FileWriter(path);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(content);
            System.out.println("Sample 'article.txt' created with " +
                               content.split("\n").length + " lines.");
        } catch (IOException e) {
            System.err.println("Could not create sample file: " + e.getMessage());
        }
    }
}
