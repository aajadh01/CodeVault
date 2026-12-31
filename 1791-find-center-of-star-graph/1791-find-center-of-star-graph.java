class Solution {
    public int findCenter(int[][] edges) {
        // Map<Integer,Integer> a = new HashMap<>();
        // int len = edges.length;
        // for(int i=0;i<len;i++)
        // {
        //     int val1 = edges[i][0];
        //     int val2 = edges[i][1];
        //     a.put(val1,a.getOrDefault(val1,0)+1);
        //     a.put(val2,a.getOrDefault(val2,0)+1);
        // }
        // //System.out.println(a);
        // for(Integer k : a.keySet())
        // {
        //     if(a.get(k)==len) return k;
        // }
        // return 0;
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]) return edges[0][0];
        return edges[0][1];
    }
}