// Last updated: 12/29/2026, 9:22:25 AM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3      int k=0;
4      for(int i=0;i<nums.length;i++){
5        if(nums[i]!=val){
6
7        
8           nums[k]=nums[i];
9           k++;
10        }
11      }
12      return k;
13    }
14}