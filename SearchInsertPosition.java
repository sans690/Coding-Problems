// Given a sorted array of distinct integers and a target value, return the index if the target is found. 
// If not, return the index where it would be if it were inserted in order.

public class SearchInsertPosition {
    class Solution {

        public static int searchInsert(int[] originalArray, int target) {
            for (int i = 0; i < originalArray.length; i++) {
                if (target == originalArray[i]) {
                    return i;
                }
                if (target < originalArray[i]) {
                    return i;
                }
            }
            return originalArray.length;
        }

        public static void main(String[] args) {
            int[] originalArray = { 1, 3, 5, 6 };
            int target = 7;
            int output = Solution.searchInsert(originalArray, target);
            System.out.println(output);
        }
    }
}