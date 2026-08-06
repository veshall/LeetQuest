/*
Problem:
744. Find Smallest Letter Greater Than Target

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary search the sorted letters array. When the middle letter is greater
than target, record it as a candidate and keep searching the left half for
a smaller valid candidate. Otherwise move right. If no letter is greater,
the default answer letters[0] (wrap-around) is returned.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
The wrap-around case is handled by initializing the answer to letters[0],
so when no greater letter exists the first letter is returned.
*/

class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left = 0;
        int right = letters.length - 1;
        char ans = letters[0];

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (letters[mid] > target) {
                ans = letters[mid];
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}