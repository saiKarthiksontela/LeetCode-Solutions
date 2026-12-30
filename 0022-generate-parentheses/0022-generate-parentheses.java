class Solution {

    ArrayList<String> result = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        par(n, 0, 0, "");
        return result;
    }

    void par(int n, int open, int close, String str){

        if(str.length() == n*2){
            result.add(str);
            return;
        }


        if(open < n)
            par(n, open+1, close, str+"(");
        if(close < open)
            par(n, open, close+1, str+")");

}

}
