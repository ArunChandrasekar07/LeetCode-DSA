class Solution {
    public int minCostConnectPoints(int[][] points) {
        boolean[] vis=new boolean[points.length];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.add(new int[]{0,0});
        int totcost=0;
        while(!pq.isEmpty()){
            int[] que=pq.poll();
            int dis=que[0];
            int node=que[1];
            if(vis[node]==true){
                continue;
            }
            vis[node]=true;
            totcost+=dis;
            for(int i=0;i<points.length;i++){
                if(!vis[i]){
                    int dist=(Math.abs(points[node][0]-points[i][0])+Math.abs(points[node][1]-points[i][1]));
                    pq.add(new int[]{dist,i});
                }
            }
        }
        return totcost;
    }
}