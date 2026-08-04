/*
Problem:
35. Search Insert Position

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary Search

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
Standard lower-bound binary search. If target is not found, the
loop ends with low pointing to the first index where target
would be inserted, so the answer is simply low.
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
