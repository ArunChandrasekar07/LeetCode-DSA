class Solution {
    public static int find(int i,int[] parent){
        if(parent[i]==i){
            return i;
        }
        return parent[i]=find(parent[i],parent);
    }
    public static void union(int i,int j,int[] parent){
        int rootA=find(i,parent);
        int rootB=find(j,parent);
        if(rootA!=rootB){
            parent[rootA]=rootB;
        }
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        HashMap<String,Integer> hm=new HashMap<>();
        int[] parent=new int[accounts.size()];
        for(int i=0;i<accounts.size();i++){
            parent[i]=i;
        }
        for(int i=0;i<accounts.size();i++){
            for(int j=1;j<accounts.get(i).size();j++){
                if(!hm.containsKey(accounts.get(i).get(j))){
                    hm.put(accounts.get(i).get(j),i);
                }
                else{
                    union(i,hm.get(accounts.get(i).get(j)),parent);
                }
            }
        }
        HashMap<Integer,List<String>> merged=new HashMap<>();
        List<List<String>> ans=new ArrayList<>();
        for(String mail:hm.keySet()){
            int root=find(hm.get(mail),parent);
            if(!merged.containsKey(root)){
                merged.put(root,new ArrayList<>());
            }
            merged.get(root).add(mail);
        }
        for(int x:merged.keySet()){
            Collections.sort(merged.get(x));
            List<String> temp=new ArrayList<>();
            temp.add(accounts.get(x).get(0));
            temp.addAll(merged.get(x));
            ans.add(temp);
        }
        return ans;
    }
}