public class TextUtils {
    /**
     * Checks whether text reads the same from both ends.
     * Letter case and punctuation are ignored.
     */
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        // Move from the outside toward the center.
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            // Skip punctuation and spaces on the left.
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }
            // Skip punctuation and spaces on the right.
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }

            // Compare characters without regard to letter case.
            if (Character.toLowerCase(text.charAt(left))
                    != Character.toLowerCase(text.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Counts all vowels (a, e, i, o, u), regardless of case.
     * Null text is treated as having zero vowels.
     */
    public static int countVowels(String text) {
        if (text == null) {
            return 0;
        }

        int count = 0;
        // Convert the text to lowercase so both upper- and lowercase vowels match.
        for (char character : text.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(character) >= 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * Reverses the order of words while removing extra outer whitespace.
     * Word separation is based on one or more whitespace characters.
     */
    public static String reverseWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return "";
        }
        // Each whitespace-separated sequence becomes a word.
        String[] words = text.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();
        // Append words from the end to the beginning.
        for (int i = words.length - 1; i >= 0; i--) {
            if (reversed.length() > 0) {
                reversed.append(' ');
            }
            reversed.append(words[i]);
        }
        return reversed.toString();
    }

    /**
     * Converts text to title case: the first letter of each word is uppercase
     * and every remaining letter is lowercase.
     */
    public static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        // Track whether the next character begins a word.
        boolean startOfWord = true;
        for (char character : text.toCharArray()) {
            if (Character.isWhitespace(character)) {
                result.append(character);
                startOfWord = true;
            } else if (startOfWord) {
                // Capitalize the first character of the current word.
                result.append(Character.toUpperCase(character));
                startOfWord = false;
            } else {
                // Lowercase all remaining characters.
                result.append(Character.toLowerCase(character));
            }
        }
        return result.toString();
    }

    /**
     * Demonstrates the TextUtils operations using several sample values.
     */
    public static void main(String[] args) {
        // Test isPalindrome with normal, punctuation, null, and empty inputs.
        System.out.println("isPalindrome:");
        System.out.println("  Madam -> " + isPalindrome("Madam"));
        System.out.println("  A man, a plan, a canal: Panama -> "
                + isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("  null -> " + isPalindrome(null));
        System.out.println("  empty -> " + isPalindrome(""));

        // Test countVowels with mixed case, null, empty, and no-vowel inputs.
        System.out.println("countVowels:");
        System.out.println("  Hello World -> " + countVowels("Hello World"));
        System.out.println("  AEIOUaeiou -> " + countVowels("AEIOUaeiou"));
        System.out.println("  null -> " + countVowels(null));
        System.out.println("  empty -> " + countVowels(""));

        // Test reverseWords with regular, extra-space, null, and empty inputs.
        System.out.println("reverseWords:");
        System.out.println("  Hello Java World -> " + reverseWords("Hello Java World"));
        System.out.println("   One   two  three  -> " + reverseWords("  One   two  three  "));
        System.out.println("  null -> " + reverseWords(null));
        System.out.println("  empty -> " + reverseWords(""));

        // Test capitalize with mixed case, multiple words, null, and empty inputs.
        System.out.println("capitalize:");
        System.out.println("  hELLO wORLD -> " + capitalize("hELLO wORLD"));
        System.out.println("  jAVA tEXT uTILS -> " + capitalize("jAVA tEXT uTILS"));
        System.out.println("  null -> " + capitalize(null));
        System.out.println("  empty -> " + capitalize(""));
    }
}
