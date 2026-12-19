class Solution {
    public List<String> generateParenthesis(int n) {
        
        List<String> answer = new ArrayList<>();
        StringBuilder subset = new StringBuilder();

        dfs(0, 0, n, answer, subset);

        return answer;
    }

    public void dfs(int open, int close, int n, List<String> answer, StringBuilder subset){

        if(open == n && close == n){
            answer.add(subset.toString());
            return;
        }

        if(open < n){
            subset.append('(');
            dfs(open + 1, close, n, answer, subset);
            subset.deleteCharAt(subset.length() - 1);

        }

        if(close < open){
            subset.append(')');
            dfs(open, close + 1, n, answer, subset);
            subset.deleteCharAt(subset.length() - 1);
        }
    }
}