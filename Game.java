
import java.util.*;


class Game  {

    public static boolean updateBoard(char[][] board, 
    int[] boardDimensions, int[] position, char c) {

        int boardRowLength = boardDimensions[0];
        int boardColumnLength = boardDimensions[1];

        if ((position[0] >= boardRowLength) || 
            (position[0] < 0) || 
            (position[1] >= boardColumnLength) ||
            (position[1] < 0)
        ) {
            System.out.println("Position does not exist. Try again.");
            return false;
        }

        if ((board[position[0]][position[1]] == 'O') || (board[position[0]][position[1]] == 'X')){
            System.out.println("Position already taken");
            return false;
        }

        board[position[0]][position[1]] = c;

        return true;

    }

    public static void printBoard(char[][] board){

        System.out.println("--------- printStart --------");

        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
                System.out.print(board[i][j]);
            }

            System.out.println();
        }

        System.out.println("-------- printEnd ----------");
    }

    public static boolean checkFullBoard(char[][] board){
        
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
         
               if (board[i][j] == '0'){
                    return false;
                }
         
            }
        }

        return true;

    }

    public static boolean isMyTurn(int player, int turn){
        return player == turn;
    }

    public static boolean checkRow(char[][] board, 
                                 int row, char c){

        char[] boardRow = board[row];

        for (int i = 0; i < boardRow.length; i++){
            if ((boardRow[i] != c)){
                return false;
            }
        }

        return true;
    }

    public static boolean checkCol(char[][] board, 
                                   int col, char c) {

        for (int i = 0; i < board.length; i++){
            if ((board[i][col] != c)){
                return false;
            }
        }

        return true;
    }

    public static int upperLeft(char[][] board, int row, 
    int col, char c) {

        int count = 0;

        int i = row - 1;
        int j = col - 1;

        while (i >= 0 && j >= 0 && board[i][j] == c) {
            count++;
            i--;
            j--;
        }

        return count;
    }

    public static int lowerRight(char[][] board, int row, int col, char c) {
        
        int count = 0;

        int i = row + 1;
        int j = col + 1;

        while (i < board.length && j < board[i].length && board[i][j] == c) {
            count++;
            i++;
            j++;
        }

        return count;
    }

    public static int upperRight(char[][] board, int row, int col, char c) {
        int count = 0;

        int i = row - 1;
        int j = col + 1;

        while (i >= 0 && j < board[i].length && board[i][j] == c) {
            count++;
            i--;
            j++;
        }

        return count;
    }

    public static int lowerLeft(char[][] board, int row, int col, char c) {
        int count = 0;

        int i = row + 1;
        int j = col - 1;

        while (i < board.length && j >= 0 && board[i][j] == c) {
            count++;
            i++;
            j--;
        }

        return count;
    }
    
    public static boolean checkDiagnol(char[][] board, int row, int col, char c) {


    
        int leftDiagonal = 1 + upperLeft(board, row, col, c)
            + lowerRight(board, row, col, c);


    
        int rightDiagonal = 1 + upperRight(board, row, col, c)
                + lowerLeft(board, row, col, c);


    
        return leftDiagonal == board.length || rightDiagonal == board.length;
    
    }

    public static boolean checkWinCondition(char[][] board, 
    int[] position, char c) {

        // check

        int row = position[0];
        int col = position[1];

        if (checkRow(board, row, c) || checkCol(board, col, c) 
         || checkDiagnol(board, row, col, c)){
                
            return true;
        }

        return false;
    }



    public static void main(String[] args){

        System.out.println("Hello Tictactoe");

        Scanner sc = new Scanner(System.in);

        char[][] board = {
                        {'0','0','0'}, 
                        {'0','0','0'}, 
                        {'0','0','0'}
        };

        int[] boardDimensions = {3,3};
        //int[]  position = {1,2};
        
        int player = 1;

        while(true){
            
            printBoard(board);
            int row;
            int col;
            char c;
            int[] position = new int[2];

            System.out.println("Player " + player);
            System.out.println(" X or O: ");
            c = sc.next().charAt(0);
            System.out.println("Row: ");
            row = sc.nextInt();
            System.out.println("Col: ");
            col = sc.nextInt();

            if ((player == 1) && (c == 'O')){
                System.out.println("Player 1 only plays X");
                return;
            }

            if ((player == 2) && (c == 'X')){
                System.out.println("Player 2 only plays O");
                return;
            }

            position[0] = row;
            position[1] = col;


            if (checkFullBoard(board)){
                System.out.println("Game Over. No Winner. Full Board");
                return;
            }

            while(!updateBoard(board, boardDimensions, position, c)){
                                    
                if ((player == 1) && (c == 'O')){
                    System.out.println("Player 1 only plays X");
                    return;
                }

                if ((player == 2) && (c == 'X')){
                    System.out.println("Player 2 only plays O");
                    return;
                }
                                              
                System.out.println("Player " + player);
                System.out.println(" X or O: ");
                c = sc.next().charAt(0);
                System.out.println("Row: ");
                row = sc.nextInt();
                System.out.println("Col: ");
                col = sc.nextInt();

                position[0] = row;
                position[1] = col;

            }

            if (checkWinCondition(board, position, c)){
                printBoard(board);
                System.out.println("Game Over. Player " + player + " has won!");
                return;
            }

            if (checkFullBoard(board)){
                System.out.println("No Winner: Board Full");
                return;
            }


            if (player == 1){
                player = 2;
            } else {
                player = 1;
            }

            
        }
    
    }

}