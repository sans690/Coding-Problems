// need to account for negatives, regular palindrome, and fails
public class PalindromeNumber {
    static class Solution {

        Boolean bool;
        public boolean isPalindrome(int x) {
            String strNum = Integer.toString(x);
            // System.out.println(strNum);
            StringBuilder reverseStrNum = new StringBuilder(strNum);
            reverseStrNum.reverse();
            // System.out.println(reverseStrNum);
            if (strNum.equals(reverseStrNum.toString())) {
                return true;
            }
            return false;
        }

        public static void main(String[] args) {
            Solution solution = new Solution();
            Boolean bool = solution.isPalindrome(-121);
            System.out.println(bool);
        }
    }

}
