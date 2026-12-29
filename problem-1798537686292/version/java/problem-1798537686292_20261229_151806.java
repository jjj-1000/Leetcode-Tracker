// Last updated: 12/29/2026, 3:18:06 PM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        Arrays.sort(nums);
4        Set<List<Integer>> l= new HashSet<>();
5        for(int i=0;i<nums.length-2;i++){
6            int left=i+1;
7            int right=nums.length-1;
8            while(left<right){
9                int s=nums[i]+nums[left]+nums[right];
10                if(s==0){
11                    l.add(Arrays.asList(nums[i],nums[left],nums[right]));
12                    left++;
13                    right--;
14                }else if(s<0){
15                    left++;
16                }else{
17                    right--;
18                }
19            }
20        }
21        return new ArrayList<>(l);
22    }
23}