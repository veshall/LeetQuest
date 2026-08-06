/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return       -1 if num is higher than the picked number
 *               1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

/*
Problem:
374. Guess Number Higher or Lower

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary search the range 1 to n. The guess API tells us whether the picked
number is higher or lower than mid, so we shrink the range accordingly.
Return mid when guess returns 0.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
Identical structure to a standard binary search; guess(mid) is the
comparison operator.
*/

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int low = 1;
        int high = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int result = guess(mid);

            if (result == -1) {
                high = mid - 1;
            } else if (result == 1) {
                low = mid + 1;
            } else {
                return mid;
            }
        }

        return -1;
    }
}