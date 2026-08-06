/*
Problem:
268. Missing Number

Difficulty:
Easy

Topic:
Arrays

Approach:
Use the sum formula for the first n natural numbers. The expected sum is
n * (n + 1) / 2. Subtract the actual sum of the array to get the missing
number, since exactly one value in 0..n is absent.

Time Complexity:
O(n)

Space Complexity:
O(1)

Notes:
Works because every number in 0..n appears at most once in the array.
*/

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }
}