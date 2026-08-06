/*
Problem:
69. Sqrt(x)

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary search for the largest mid such that mid * mid <= x. Use long for
the square to avoid overflow. The answer is the floor of sqrt(x), so when
the loop ends return low - 1. The search range is 1 to x / 2 because the
square root of x is at most x / 2 for x > 1.

Time Complexity:
O(log x)

Space Complexity:
O(1)

Notes:
Edge cases: x = 1 returns 1 directly, and x = 0 returns 0 because the
loop never runs.
*/

class Solution {
    public int mySqrt(int x) {
        if (x == 1) return 1;
        int low = 1;
        int high = x / 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long square = (long) mid * mid;

            if (square == x) {
                return mid;
            } else if (square < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low - 1;
    }
}