import java.util.Arrays;

/**
 * Valid Anagram (LeetCode 242)
 */
class Solution {
    // Optimal approach: O(n) time and O(1) space for lowercase English letters.
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        for (char c : t.toCharArray()) {
            freq[c - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    // Brute-force approach: O(n log n) time and O(n) space.
    public boolean isAnagramBruteForce(String s, String t) {
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        Arrays.sort(sChar);
        Arrays.sort(tChar);

        return Arrays.equals(sChar, tChar);
    }
}
