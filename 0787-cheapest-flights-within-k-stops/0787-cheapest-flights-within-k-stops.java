class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> li=new ArrayList<>();
        for(int i=0;i<n;i++){
            li.add(new ArrayList<>());
        }
        for(int[] f:flights){
            li.get(f[0]).add(new int[]{f[1],f[2]});
        }
        int[][] dis=new int[n][k+2];
        for(int[] d:dis){
            Arrays.fill(d,Integer.MAX_VALUE);
        }
        dis[src][0]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        pq.add(new int[]{src,0,0});
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            int node=cur[0];
            int price=cur[1];
            int stop=cur[2];
            if(price>dis[node][stop]){
                continue;
            }
            if(node==dst){
                return price;
            }
            if(stop>k){
                continue;
            }
            for(int[] nd:li.get(node)){
                int newstop=stop+1;
                int newprice=price+nd[1];
                if(newprice<dis[nd[0]][newstop]){
                    dis[nd[0]][newstop]=newprice;
                    pq.add(new int[]{nd[0],newprice,newstop});
                }
            }
        }
        return -1;
    }
}