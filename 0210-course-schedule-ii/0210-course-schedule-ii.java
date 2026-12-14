class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] inDegree=new int[numCourses];
        int[] ans=new int[numCourses];
        int ind=0;
        List<List<Integer>> li=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            li.add(new ArrayList<>());
        }
        for(int[] n:prerequisites){
            li.get(n[1]).add(n[0]);
            inDegree[n[0]]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<inDegree.length;i++){
            if(inDegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int cur=q.poll();
            ans[ind++]=cur;
            for(int next:li.get(cur)){
                inDegree[next]--;
                if(inDegree[next]==0){
                    q.add(next);
                }
            }
        }
        if(ind==numCourses){
            return ans;
        }
        else{
            return new int[0];
        }
    }
}