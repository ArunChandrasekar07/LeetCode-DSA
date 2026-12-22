class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> li=new ArrayList<>();
        for(int i=0;i<=n;i++){
            li.add(new ArrayList<>());
        }
        for(int[] t:times){
            li.get(t[0]).add(new int[]{t[1],t[2]});
        }
        int[] dis=new int[n+1];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[k]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        pq.add(new int[]{k,0});
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            int des=cur[0];
            int d=cur[1];
            if(d>dis[des]){
                continue;
            }
            for(int[] node:li.get(des)){
                int newdis=d+node[1];
                if(newdis<dis[node[0]]){
                    dis[node[0]]=newdis;
                    pq.add(new int[]{node[0],newdis});
                }
            }
        }
        int max=0;
        for(int i=1;i<dis.length;i++){
            if(dis[i]==Integer.MAX_VALUE){
                return -1;
            }
            max=Math.max(max,dis[i]);
        }
        return max;
    }
}