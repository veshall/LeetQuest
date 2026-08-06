import java.util.ArrayList;
import java.util.List;

/*
Problem:
2089. Find Target Indices After Sorting Array

Difficulty:
Easy

Topic:
Arrays

Approach:
Sort the array with counting sort using a frequency table (values are
bounded 0-100). Then scan the sorted array and collect every index whose
value equals target.

Time Complexity:
O(n + k), where k = 100

Space Complexity:
O(n + k)

Notes:
Counting sort is a good fit because the problem constrains values to 0-100.
*/

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int[] freq = new int[101];
        int[] sortedArr = new int[nums.length];
        int count = 0;

        for (int num : nums) {
            freq[num]++;
        }

        for (int i = 0; i < freq.length; i++) {
            while (freq[i] > 0) {
                sortedArr[count++] = i;
                freq[i]--;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < sortedArr.length; i++) {
            if (sortedArr[i] == target) {
                result.add(i);
            }
        }

        return result;
    }
}