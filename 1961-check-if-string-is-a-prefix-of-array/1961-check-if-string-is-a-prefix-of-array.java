class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String st:words){
            if(i+st.length()>s.length()){
                return false;
            }
            if(!st.equals(s.substring(i,i+st.length()))){
                return false;
            }
            i+=st.length();
            if(i==s.length()){
                return true;
            }
        }
        return false;
    }
}