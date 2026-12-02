class Solution {
    public boolean exist(char[][] board, String word) {
        // Searching i {from 0 to lenght of the board}
        for(int i = 0; i < board.length; i++) {
            // Searchinf j {from 0 to lenght of the board}
            for(int j = 0; j < board[0].length; j++) {
                if(solve(board, word, i, j, 0))
                    return true;
            }
        }
        return false;
    }
    boolean solve(char[][] board, String word,   // 3 variables banaye h 1) i for right 2) j for down 3) k is lenght of word
                  int i, int j, int k) {         // k would see that the the iven words equals to the actual board or not
                  if(k == word.length()) return true;      // agr k == word.length ke equal hogya then (word ka char == actual length of that box)

        if(i < 0 || j < 0 || i >= board.length ||
           j >= board[0].length ||               //{i < 0 || j < 0} and i board ke length se bda hojaye ya j lenght of board se bda hojaye ya board ke char i and j ke equal nhi hote h toh retuen FALSE;
           board[i][j] != word.charAt(k))
            return false;                           // i and j moves, till the end of length of the boards 

        char temp = board[i][j];
        board[i][j] = '#';                //registered 

        boolean found =
            solve(board, word, i+1, j, k+1) ||           //searching
            solve(board, word, i-1, j, k+1) ||
            solve(board, word, i, j+1, k+1) ||
            solve(board, word, i, j-1, k+1);

        board[i][j] = temp;              // registered{Ans}

        return found;
    }
}