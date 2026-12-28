// Last updated: 12/28/2026, 2:13:57 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max= 0;
4        for(int i=0;i<nums.length;i++){
5            for(int j=i+1;j<nums.length;j++){
6            int curr = (nums[i]-1)*(nums[j]-1);
7            max=Integer.max(max,curr);
8            }
9        }
10        return max;
11    }
12}