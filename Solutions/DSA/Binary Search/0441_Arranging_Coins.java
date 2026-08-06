/*
Problem:
441. Arranging Coins

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary search for the largest row count k such that the triangular number
k * (k + 1) / 2 does not exceed n. Use long for the triangular number to
avoid overflow. When the loop ends, right is the largest valid k.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
The answer is the floor of the largest k whose triangular number fits in n,
so returning right after the loop is correct.
*/

class Solution {
    public int arrangeCoins(int n) {
        int left = 0;
        int right = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long gaussValue = (long) mid * (mid + 1) / 2;
            if (gaussValue == n) {
                return mid;
            } else if (gaussValue < n) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return right;
    }
}