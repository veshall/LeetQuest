import java.util.Arrays;

/*
Problem:
1385. Find the Distance Value Between Two Arrays

Difficulty:
Easy

Topic:
Binary Search

Approach:
Sort arr2. For each value in arr1, binary search arr2 for the closest value.
If any value within distance d is found, arr1[i] does not count; otherwise
it contributes to the distance value.

Time Complexity:
O(n log m)

Space Complexity:
O(1)

Notes:
The binary search moves toward arr1[i] until it lands on the nearest value
in arr2, so the distance check is accurate.
*/

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int count = 0;

        for (int i = 0; i < arr1.length; i++) {
            int left = 0;
            int right = arr2.length - 1;
            boolean found = false;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (Math.abs(arr1[i] - arr2[mid]) <= d) {
                    found = true;
                    break;
                } else if (arr2[mid] < arr1[i]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            if (!found) {
                count++;
            }
        }

        return count;
    }
}
