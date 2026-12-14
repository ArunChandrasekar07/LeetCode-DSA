class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    List<Integer> path=new ArrayList<>();
    public void dfs(int node,int[][] graph){
        if(node==graph.length-1){
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int next:graph[node]){
            path.add(next);
            dfs(next,graph);
            path.remove(path.size()-1);
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        path.add(0);
        dfs(0,graph);
        return ans;
    }
}