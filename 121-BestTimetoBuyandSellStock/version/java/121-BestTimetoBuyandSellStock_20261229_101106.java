// Last updated: 12/29/2026, 10:11:06 AM
1class Solution {
2    public int maxProfit(int[] p) {
3       int min=p[0];
4       int pr=0;
5       int max=0;
6       for(int i=1;i<p.length;i++){
7        if(p[i]<min){
8            min=p[i];
9        }else{
10            pr=p[i]-min;
11            if(pr>max){
12                max=pr;
13            }
14        }
15       }
16       return max; 
17    }
18}