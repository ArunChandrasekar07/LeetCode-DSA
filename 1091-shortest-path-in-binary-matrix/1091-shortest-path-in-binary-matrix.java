class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int[] dr={-1,-1,-1,0,0,1,1,1};
        int[] dc={-1,0,1,-1,1,-1,0,1};
        if(grid[0][0]==1){
            return -1;
        }
        int n=grid.length;
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,0,1});
        while(!q.isEmpty()){
            int[] cur=q.poll();
            int r=cur[0];
            int c=cur[1];
            int d=cur[2];
            if(r==n-1 && c==n-1){
                return d;
            }
            for(int i=0;i<8;i++){
                int nr=dr[i]+r;
                int nc=dc[i]+c;
                if(nc<0 || nr<0 || nc>=n || nr>=n){
                    continue;
                }
                if(grid[nr][nc]==0){
                    q.add(new int[]{nr,nc,d+1});
                    grid[nr][nc]=1;
                }
            }
        }
        return -1;
    }
}