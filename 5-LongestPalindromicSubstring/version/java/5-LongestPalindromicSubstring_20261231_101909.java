// Last updated: 12/31/2026, 10:19:09 AM
1class Solution {
2    public String longestPalindrome(String s) {
3        String longest = "";
4
5        for (int i = 0; i < s.length(); i++) {
6            for (int j = i + 1; j <= s.length(); j++) {
7            
8                if ((j - i) > longest.length()) {
9                    if (isPalindrome(s, i, j - 1)) {
10                        longest = s.substring(i, j);
11                    }
12                }
13            }
14        }
15        return longest;
16    }
17    private boolean isPalindrome(String s, int left, int right) {
18        while (left < right) {
19            if (s.charAt(left) != s.charAt(right)) {
20                return false; 
21            }
22            left++;
23            right--;
24        }
25        return true;
26    }
27}
28