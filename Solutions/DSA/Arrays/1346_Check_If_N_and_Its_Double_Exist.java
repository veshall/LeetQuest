import java.util.HashSet;

/*
Problem:
1346. Check If N and Its Double Exist

Difficulty:
Easy

Topic:
Arrays

Approach:
For each number, check whether its double already exists in the set, or
whether it is even and its half already exists. Return true on the first
match; otherwise add the number to the set.

Time Complexity:
O(n)

Space Complexity:
O(n)

Notes:
Order matters: an element cannot pair with itself, so the check happens
before inserting the current number.
*/

class Solution {
    public boolean checkIfExist(int[] arr) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(num * 2) || (num % 2 == 0 && set.contains(num / 2))) {
                return true;
            }
            set.add(num);
        }

        return false;
    }
}