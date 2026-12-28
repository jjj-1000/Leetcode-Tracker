// Last updated: 12/28/2026, 2:58:53 PM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3    List<Integer> l= new ArrayList<>();
4    for(int i=0;i<m;i++){
5        l.add(nums1[i]);
6    }
7    for(int num:nums2){
8        l.add(num);
9    }
10    Collections.sort(l);
11    for(int i =0;i<l.size();i++){
12        nums1[i]=l.get(i);
13    }
14    }
15}