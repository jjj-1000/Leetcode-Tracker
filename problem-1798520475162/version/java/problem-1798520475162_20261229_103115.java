// Last updated: 12/29/2026, 10:31:15 AM
1class Solution {
2    public int majorityElement(int[] nums) {
3       int c=0;
4       int n=nums.length/2;
5       HashMap<Integer,Integer> map = new HashMap<>();
6       for(int i=0;i<nums.length;i++){
7        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
8
9       }
10      for(int key:map.keySet()){
11        if(map.get(key)>n){
12            return key;
13        }
14      }
15      return -1;
16    }
17}