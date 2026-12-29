// Last updated: 12/29/2026, 1:49:12 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0;
4        int max=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i] ==1 ){
7                c++;
8                max= Integer.max(max,c);
9            }else{
10                c=0;
11            }
12        }
13        return max;
14    }
15}