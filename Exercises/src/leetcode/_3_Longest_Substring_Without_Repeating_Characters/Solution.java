package leetcode._3_Longest_Substring_Without_Repeating_Characters;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * 3. Longest Substring Without Repeating Characters
 * Medium
 * Topics
 * premium lock icon
 * Companies
 * Hint
 * Given a string s, find the length of the longest substring without duplicate characters.
 *
 *
 *
 * Example 1:
 *
 * Input: s = "abcabcbb"
 * Output: 3
 * Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
 * Example 2:
 *
 * Input: s = "bbbbb"
 * Output: 1
 * Explanation: The answer is "b", with the length of 1.
 * Example 3:
 *
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: The answer is "wke", with the length of 3.
 * Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 *
 *
 * Constraints:
 *
 * 0 <= s.length <= 105
 * s consists of English letters, digits, symbols and spaces.
 */
public class Solution {

    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int right;
        int max = 0;

        char[] chars = s.toCharArray();
        for (right = 0; right < chars.length; right++) {
            while (set.contains(chars[right])) {
                set.remove(chars[left++]);
            }
            set.add(chars[right]);
            max = Math.max(max, right - left + 1);
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(new Solution().lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(new Solution().lengthOfLongestSubstring("bbbbb")); // 1
        System.out.println(new Solution().lengthOfLongestSubstring("pwwkew")); // 3
    }
}
