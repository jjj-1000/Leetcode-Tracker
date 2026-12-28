// Last updated: 12/28/2026, 11:46:25 AM
1class Solution {
2    public int arraySign(int[] nums) {
3        
4        int c=0;
5        for(int i=0;i<nums.length;i++){
6            
7            if(nums[i]==0){
8                return 0;
9            }
10            else if(nums[i]<0){
11                c++;
12            }
13           
14            
15        }
16        if(c%2==0){
17            return 1;
18        }else{
19            return -1;
20        }
21        
22        
23    }
24}