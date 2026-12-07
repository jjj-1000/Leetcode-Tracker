// Last updated: 12/7/2026, 12:02:43 PM
1
2class Solution {
3    public int candy(int[] ratings) {
4
5        int n = ratings.length;
6
7        int[] candies = new int[n];
8
9        // Step 1: Initialize every child with 1 candy
10        for(int i = 0; i < n; i++) {
11            candies[i] = 1;
12        }
13
14        // Step 2: Left to Right
15        for(int i = 1; i < n; i++) {
16
17            if(ratings[i] > ratings[i - 1]) {
18                candies[i] = candies[i - 1] + 1;
19            }
20        }
21
22        // Step 3: Right to Left
23        for(int i = n - 2; i >= 0; i--) {
24
25            if(ratings[i] > ratings[i + 1]) {
26
27                candies[i] = Math.max(
28                    candies[i],
29                    candies[i + 1] + 1
30                );
31            }
32        }
33
34        // Step 4: Calculate total candies
35        int total = 0;
36
37        for(int i = 0; i < n; i++) {
38            total = total + candies[i];
39        }
40
41        return total;
42    }
43}
44