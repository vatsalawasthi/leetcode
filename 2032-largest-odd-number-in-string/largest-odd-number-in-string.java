class Solution {
    public String largestOddNumber(String num) {
        int n = num.length();
        String ans = "";

        for (int i = n - 1; i >= 0; i--) {
            int d = num.charAt(i) - '0';
            if (d % 2 != 0) {
                for (int j = 0; j <= i; j++) {
                    ans = ans + num.charAt(j);
                }
                return ans;
            }
        }
        return "";
    }
}