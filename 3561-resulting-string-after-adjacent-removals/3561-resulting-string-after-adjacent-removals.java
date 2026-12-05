class Solution {
    public String resultingString(String s) {
        Stack<Integer> st=new Stack<>();
        int i=0;
        while(i!=s.length()){
            if(st.size()!=0){
                int check=Math.abs((s.charAt(i)-'a')-st.peek());
                if(check==1 || check==25){
                    st.pop();
                }
                else{
                    st.push((s.charAt(i)-'a'));
                }
            }
            else{
                st.push((s.charAt(i)-'a'));
            }
            i++;
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append((char)(st.pop()+'a'));
        }
        return ans.reverse().toString();
    }
}