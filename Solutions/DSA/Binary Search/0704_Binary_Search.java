/*
Problem:
704. Binary Search

Difficulty:
Easy

Topic:
Binary Search

Approach:
Classic binary search on a sorted array. Compare the middle element with
target and shrink the range to the half where target could be. Return the
index when found, otherwise -1.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
This is the foundational template most other binary search problems build on.
*/

class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}