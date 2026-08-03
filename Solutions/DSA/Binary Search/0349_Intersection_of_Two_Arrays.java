import java.util.Arrays;

/*
Problem:
349. Intersection of Two Arrays

Difficulty:
Easy

Topic:
Arrays

Approach:
Mark every value from nums1 in a boolean lookup array. While traversing
nums2, add a marked value to the result and unmark it to avoid duplicates.

Time Complexity:
O(n + m)

Space Complexity:
O(n + m)

Notes:
The boolean lookup works because the problem constrains values to 0–1000.
*/

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] seen = new boolean[1001];

        for (int number : nums1) {
            seen[number] = true;
        }

        int[] result = new int[nums2.length];
        int resultIndex = 0;

        for (int number : nums2) {
            if (seen[number]) {
                result[resultIndex++] = number;
                seen[number] = false;
            }
        }

        return Arrays.copyOf(result, resultIndex);
    }
}