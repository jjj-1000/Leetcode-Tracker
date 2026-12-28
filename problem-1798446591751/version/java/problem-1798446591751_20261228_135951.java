// Last updated: 12/28/2026, 1:59:51 PM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k=k%n;
5        rev(nums,0,n-1);
6        rev(nums,0,k-1);
7        rev(nums,k,n-1);
8
9      
10    }
11    void rev(int[] nums,int s,int e){
12        while(s<e){
13            int t=nums[s];
14            nums[s]=nums[e];
15            nums[e]=t;
16            s++;
17            e--;
18        }
19    }
20}