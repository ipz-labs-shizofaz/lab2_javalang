
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * Lab2 Herasymchuk Danyil IO-33
 */
public final class Lab2 {

    private Lab2() {
    }

    public static void main(String[] args) {
        String modeDescription = "1 — example (hardcoded), 2 — manual input";
        int mode = 1;
        StringBuilder text = null;
        char targetLetter;
        boolean ignoreCase = true;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Choose text input mode:");
            System.out.println("  " + modeDescription);
            System.out.print("Enter 1 or 2 (press Enter for 1): ");
            String modeLine = scanner.nextLine().trim();
            if (!modeLine.isEmpty()) {
                try {
                    mode = Integer.parseInt(modeLine);
                } catch (NumberFormatException nfe) {
                    throw new IllegalArgumentException("Invalid input mode format.");
                }
            }

            if (mode == 1) {
                text = new StringBuilder("Hello, WorLd!");
            } else if (mode == 2) {
                System.out.println("Enter text (press Enter). An empty line will cause an error:");
                String input = scanner.nextLine();
                if (input == null || input.trim().isEmpty()) {
                    throw new IllegalArgumentException("Text cannot be empty.");
                }
                text = new StringBuilder(input);
            } else {
                throw new IllegalArgumentException("Mode must be 1 or 2.");
            }

            System.out.println();
            System.out.println("Input text:");
            System.out.println("  " + text.toString());

            System.out.print("Enter a single letter to count in words (e.g. 'a'): ");
            String letterLine = scanner.nextLine().trim();
            if (letterLine.isEmpty() || letterLine.length() != 1 || !Character.isLetter(letterLine.charAt(0))) {
                throw new IllegalArgumentException("You must enter a single alphabetic character.");
            }
            targetLetter = letterLine.charAt(0);

            System.out.print("Case-sensitive comparison? (y/N): ");
            String caseLine = scanner.nextLine().trim();
            if (!caseLine.isEmpty() && (caseLine.equalsIgnoreCase("y") || caseLine.equalsIgnoreCase("yes"))) {
                ignoreCase = false;
            }

            List<StringBuilder> words = parseWords(text);

            if (words.isEmpty()) {
                System.out.println("No words found in text.");
                return;
            }

            printWords(words, "Words before sorting:");

            sortWordsByLetterCount(words, targetLetter, ignoreCase);

            printWords(words, String.format("Words after sorting by ascending count of '%s':", targetLetter));
        } catch (IllegalArgumentException iae) {
            System.err.println("Input error: " + iae.getMessage());
        } catch (Exception ex) {
            System.err.println("Unexpected error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    // Parse text into a list of words (each word as StringBuilder)
    public static List<StringBuilder> parseWords(StringBuilder text) {
        List<StringBuilder> words = new ArrayList<>();
        if (text == null || text.length() == 0) {
            return words;
        }
        StringBuilder cur = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                cur.append(ch);
            } else {
                if (cur.length() > 0) {
                    words.add(cur);
                    cur = new StringBuilder();
                }
            }
        }
        if (cur.length() > 0) {
            words.add(cur);
        }
        return words;
    }

    // Count occurrences of a letter in a word
    public static int countLetterOccurrences(StringBuilder word, char target, boolean ignoreCase) {
        if (word == null || word.length() == 0) {
            return 0;
        }
        int count = 0;
        char t = target;
        if (ignoreCase) {
            t = Character.toLowerCase(t);
        }
        for (int i = 0; i < word.length(); i++) {
            char w = word.charAt(i);
            if (ignoreCase) {
                w = Character.toLowerCase(w);
            }
            if (w == t) {
                count++;
            }
        }
        return count;
    }

    // Sort words by ascending number of letter occurrences
    public static void sortWordsByLetterCount(List<StringBuilder> words, final char target, final boolean ignoreCase) {
        if (words == null) {
            return;
        }
        Collections.sort(
                words,
                new Comparator<StringBuilder>() {
            @Override
            public int compare(StringBuilder a, StringBuilder b) {
                int ca = countLetterOccurrences(a, target, ignoreCase);
                int cb = countLetterOccurrences(b, target, ignoreCase);
                if (ca != cb) {
                    return Integer.compare(ca, cb);
                }
                return 0; // stable sort keeps original order
            }
        });
    }

    // Print words list with header
    public static void printWords(List<StringBuilder> words, String header) {
        System.out.print(header + " ");
        for (int i = 0; i < words.size(); i++) {
            System.out.print(words.get(i).toString());
            if (i < words.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
