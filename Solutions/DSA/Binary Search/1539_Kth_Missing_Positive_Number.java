/*
Problem:
1539. Kth Missing Positive Number

Difficulty:
Easy

Topic:
Binary Search

Approach:
For an index mid, the number of missing positives before arr[mid] is
arr[mid] - (mid + 1). Binary search for the largest index where this count
is less than k; the kth missing number is then k + left.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
The formula arr[mid] - (mid + 1) counts how many positive integers in
1..arr[mid] are absent from the array.
*/

class Solution {
    public int findKthPositive(int[] arr, int k) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int missing = arr[mid] - (mid + 1);

            if (missing < k) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return k + left;
    }
}