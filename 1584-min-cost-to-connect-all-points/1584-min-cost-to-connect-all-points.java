class Solution {
    public int minCostConnectPoints(int[][] points) {
        int ans=0;
        boolean[] check=new boolean[points.length];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.add(new int[]{0,0});
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            int dis=cur[0];
            int node=cur[1];
            if(check[node]==true){
                continue;
            }
            check[node]=true;
            ans+=dis;
            for(int i=0;i<points.length;i++){
                if(!check[i]){
                    int man=(Math.abs(points[node][0]-points[i][0])+Math.abs(points[node][1]-points[i][1]));
                    pq.add(new int[]{man,i});
                }
            }
        }
        return ans;
    }
}