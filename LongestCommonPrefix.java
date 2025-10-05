class Solution {
    public String longestCommonPrefix(String[] strs) {
        String firstString = strs[0];
        StringBuilder prefix = new StringBuilder();

        for (int i = 0; i < firstString.length(); i++) {
            char c = firstString.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                    String result = prefix.toString();
                    System.out.println("Common Prefix: " + result);
                    return result;
                }

            }
            prefix.append(c);
        }
        String result = prefix.toString();
        System.out.println("Common Prefix: " + prefix.toString());
        return result;
    }

    public static void main(String[] args) {
        // String[] str = { "flower", "flow", "flight" };
        String[] str = { "dog", "racecar", "car" };
        Solution solution = new Solution();
        solution.longestCommonPrefix(str);
    }
}