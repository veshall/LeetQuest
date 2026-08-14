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
        int lessNum = 0, equalNum = 0;

        for (int i : nums) {
            if ( i < target) {
                lessNum++;
            }
            if ( i == target) {
                equalNum++;
            }
        }

        List<Integer> list = new ArrayList<>();

        for (int i = lessNum; i < lessNum + equalNum; i++) {
            list.add(i);
        }

        return list;
    }
}