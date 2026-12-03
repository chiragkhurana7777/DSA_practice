class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        StringBuilder st = new StringBuilder();
        make(st,n,0,0);
        return ans;
    }
    private void make(StringBuilder st , int n,int open,int close){
        if(open==n && close==n){
            ans.add(st.toString());
            return;
        }
        
        if(open<n){
            st.append('(');
            make(st,n,open+1,close); 
            st.deleteCharAt(st.length()-1); // backtracking
        }
        if(close<open){
            st.append(')');

            make(st,n,open,close+1);
            st.deleteCharAt(st.length()-1);
        }
    }
}