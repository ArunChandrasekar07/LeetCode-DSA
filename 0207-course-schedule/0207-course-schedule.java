class Solution {
    List<List<Integer>> li=new ArrayList<>();
    boolean[] visited;
    boolean[] pathVisited;
    public boolean dfs(int node){
        visited[node]=true;
        pathVisited[node]=true;
        for(int neigh: li.get(node)){
            if(!visited[neigh]){
                if(dfs(neigh)){
                    return true;
                }
            }
            else if(pathVisited[neigh]){
                return true;
            }
        }
        pathVisited[node]=false;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for(int i=0;i<numCourses;i++){
            li.add(new ArrayList<>());
        }
        for(int[] p:prerequisites){
            li.get(p[1]).add(p[0]);
        }
        visited=new boolean[numCourses];
        pathVisited=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(!visited[i]){
                if(dfs(i)){
                    return false;
                }
            }
        }
        return true;
    }
}