/*
Use this template to find an exact target in a sorted integer array.

Time Complexity: O(log n)
Space Complexity: O(1)
*/
class BinarySearchTemplate {
    static int binarySearch(int[] values, int target) {
        int left = 0;
        int right = values.length - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (values[middle] == target) {
                return middle;
            }
            if (values[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }
}
