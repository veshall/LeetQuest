/*
Problem:
367. Valid Perfect Square

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary search the range 0 to num / 2 for a value whose square equals num.
Use long for the mid and square to avoid overflow. The loop ends without a
match if num is not a perfect square.

Time Complexity:
O(log num)

Space Complexity:
O(1)

Notes:
Edge cases: num < 2 is always a perfect square (0 and 1).
*/

class Solution {
    public boolean isPerfectSquare(int num) {
        if (num < 2) return true;
        long left = 0;
        long right = num / 2;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long check = mid * mid;

            if (check == num) {
                return true;
            } else if (check < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }
}