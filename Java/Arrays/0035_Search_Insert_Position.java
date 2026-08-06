/*
Problem:
35. Search Insert Position

Difficulty:
Easy

Topic:
Binary Search

Approach:
Use binary search to find the target. If the target is absent, the low
pointer finishes at the index where the target should be inserted.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
After the search ends, low represents the first valid insertion position.
*/

class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }
}