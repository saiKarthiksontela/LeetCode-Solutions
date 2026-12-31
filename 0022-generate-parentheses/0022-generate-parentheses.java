class Solution {

    List<String> result = new ArrayList<>();
    
    public List<String> generateParenthesis(int n) {
        par(n, 0, 0, "");
        return result;

    }

    public void par(int n, int open, int closed, String str){

        if(str.length() == 2*n){
            result.add(str);
            return;
        }
        if(open < n)
            par(n, open + 1, closed, str+"(");

        if(closed < open)
            par(n, open, closed+1, str+")");
    }
}