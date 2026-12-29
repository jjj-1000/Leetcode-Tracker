// Last updated: 12/29/2026, 9:44:57 AM
1class Solution {
2    public int[] plusOne(int[] d) {
3        int n=d.length;
4        for(int i=n-1;i>=0;i--){
5            if(d[i]<9){
6                d[i]=d[i]+1;
7                return d;
8            }else{
9                d[i]=0;
10            }
11        }
12        int[] arr= new int[n+1];
13        arr[0]=1;
14       return arr; 
15    }
16}