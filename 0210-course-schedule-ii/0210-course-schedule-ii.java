class Solution {
    List<List<Integer>> li=new ArrayList<>();
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indegree=new int[numCourses];
        int index=0;
        int[] ans=new int[numCourses];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            li.add(new ArrayList<>());
        }
        for(int[] p:prerequisites){
            li.get(p[1]).add(p[0]);
            indegree[p[0]]++;
        }
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr=q.poll();
            ans[index++]=curr;
            for(int next:li.get(curr)){
                indegree[next]--;
                if(indegree[next]==0){
                    q.add(next);
                }
            }
        }
        if(index==numCourses){
            return ans;
        }
        else{
            return new int[0];
        }
    }
}