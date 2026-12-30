// Last updated: 12/30/2026, 11:49:21 AM
1class Solution {
2        public List<List<Integer>> generate(int num) {
3            List<List<Integer>> p=new ArrayList<>();
4            for(int i=0;i<num;i++){
5                List<Integer> l= new ArrayList<>();
6                 p.add(l);
7                 for(int j=0;j<=i;j++){
8                    if(j==0 || j==i){
9                        l.add(1);
10                    }else{
11                        l.add(p.get(i-1).get(j-1)+p.get(i-1).get(j));
12                    }
13                 }  
14            }
15        return p;
16    }
17}