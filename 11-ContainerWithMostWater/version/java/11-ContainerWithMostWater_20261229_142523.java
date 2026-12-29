// Last updated: 12/29/2026, 2:25:23 PM
1class Solution {
2    public int maxArea(int[] h) {
3        int w=0;
4        int hi=0;
5        int mxa=0;
6        int left=0;
7        int right=h.length-1;
8        while(left<right){
9             hi=Integer.min(h[left],h[right]);
10             w=right-left;
11             int a=w*hi;
12             mxa=Integer.max(mxa,a);
13             if(h[left]<h[right]){
14                left++;
15
16             }else{
17                right--;
18             }
19        }
20        return mxa;
21    }
22}