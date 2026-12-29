// Last updated: 12/29/2026, 9:11:39 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        // HashSet<Integer> set = new HashSet<>();
4        
5        // for(int x:nums){
6        //     set.add(x);
7        // }
8        // return set.size();
9        // int c=0;
10        // for(int i=0;i<nums.length;i++){
11        //     for(int j=i+1;j<nums.length;j++){
12        //         if(nums[i]!=nums[j]){
13        //              c++;
14        //         }
15        //     }
16        // }
17        // return c;
18        int k=1;
19        for(int i=1;i<nums.length;i++){
20            if(nums[i]!=nums[i-1]){
21                nums[k]=nums[i];
22                k++;
23            }
24        }
25        return k;
26    }
27}