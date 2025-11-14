import java.util.ArrayList;
import java.util.List;

public class KMPAlgorithm {
    private static int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        lps[0] = 0;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static List<Integer> search(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        if (pattern.isEmpty()) return indices;

        int n = text.length();
        int m = pattern.length();
        int[] lps = computeLPS(pattern);

        int i = 0;
        int j = 0;

        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                j++;
                i++;
            }

            if (j == m) {
                indices.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return indices;
    }

    public static void main(String[] args) {
        String text1 = "ABABDABACDABABCABAB";
        String pattern1 = "ABAB";
        System.out.println("Test 1 (Short): Text = " + text1 + ", Pattern = " + pattern1);
        List<Integer> result1 = search(text1, pattern1);
        System.out.println("Found at indices: " + result1);

        String text2 = "The quick brown fox jumps over the lazy dog. The quick brown fox.";
        String pattern2 = "quick brown fox";
        System.out.println("\nTest 2 (Medium): Text = " + text2 + ", Pattern = " + pattern2);
        List<Integer> result2 = search(text2, pattern2);
        System.out.println("Found at indices: " + result2);

        String text3 = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. "
                + "Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. "
                + "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris "
                + "nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in "
                + "reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. "
                + "Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia "
                + "deserunt mollit anim id est laborum.";
        String pattern3 = "dolor";
        System.out.println("\nTest 3 (Long): Text = " + text3 + ", Pattern = " + pattern3);
        List<Integer> result3 = search(text3, pattern3);
        System.out.println("Found at indices: " + result3);
    }
}