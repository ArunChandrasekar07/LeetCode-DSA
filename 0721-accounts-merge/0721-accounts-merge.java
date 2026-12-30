class Solution {
    public static void union(int i,int j,int[] parent){
        int Ra=find(parent,i);
        int Rb=find(parent,j);
        if(Ra!=Rb){
            parent[Ra]=Rb;
        }
    }
    public static int find(int[] parent,int check){
        if(parent[check]==check){
            return parent[check];
        }
        return parent[check]=find(parent,parent[check]);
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
        for(String x:hm.keySet()){
            int root=find(parent,hm.get(x));
            if(!merged.containsKey(root)){
                merged.put(root,new ArrayList<>());
            }
            merged.get(root).add(x);
        }
        List<List<String>> ans=new ArrayList<>();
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