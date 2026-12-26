class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        if (bulbs==null || bulbs.isEmpty()) {
            return ans;
        }
        Collections.sort(bulbs);
        int x=bulbs.get(0);
        int count=1;
        for(int i=1;i<bulbs.size();i++){
            if(x==bulbs.get(i)){
                count++;
            }
            else{
                if(count%2!=0){
                    ans.add(x);
                }
                x=bulbs.get(i);
                count=1;
            }
        }
        if(count%2!=0){
            ans.add(x);
        }
        return ans;
    }
}