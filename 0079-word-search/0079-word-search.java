class Solution {
    public boolean exist(char[][] board, String word) {

        int n = board.length;
        int m = board[0].length;

        boolean[][] visited = new boolean[n][m];

        for (int i = 0; i < n; i++){

            for (int j = 0; j < m; j++){

                if(board[i][j] == word.charAt(0)){

                    if(helper(board, word, i, j, 0, visited)) return true;

                }
            }
        }

        return false;
        
    }

    private boolean helper(char[][] board, String word, int i, int j, int k, boolean[][] visited){

        // base case
        if(k == word.length()){
            return true;
        }

        // if index out of bound
        if(i < 0 || i >= board.length || j < 0 || j >= board[0].length) {
            return false;
        }

        // already visited or wrong char
        if(visited[i][j] || board[i][j] != word.charAt(k)){
            return false;
        }

        // mark current position visited
        visited[i][j] = true;

        boolean ans = helper(board, word, i+1, j, k+1, visited) || helper(board, word, i-1, j, k+1, visited) ||
                      helper(board, word, i, j+1, k+1, visited) || helper(board, word, i, j-1, k+1, visited);

        // backtrack 
        visited[i][j] = false;

        return ans;

    }


}