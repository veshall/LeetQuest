/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

/*
Problem:
278. First Bad Version

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary search the version range. When the middle version is bad, record it
as a candidate and search the left half for an earlier bad version.
Otherwise move right, since everything up to mid is good. The last recorded
bad version is the first one.

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
The isBadVersion call is the monotonic predicate that makes binary search
applicable: all versions before the first bad one are good.
*/

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 0;
        int right = n;
        int version = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                version = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return version;
    }
}