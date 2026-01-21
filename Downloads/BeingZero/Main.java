import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = new char[3][3];
        for(int r = 0;r < board.length;r++){
            for (int c = 0; c < board[0].length; c++) {
                board[r][c] = ' ';
            }
        }
        char player = 'X';
        boolean gameover = false;

        while(!gameover){
            printBoard(board);
            System.out.println("Player " + player + " enter: ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if(board[r][c] == ' '){
                board[r][c] = player;
                gameover = haveOwn(board,player);
                if(gameover){
                    System.out.println("Player " + player + " has won the match");
                }else{
                    player = (player == 'X') ? 'O' : 'X';
                }
            }else{
                System.out.println("Invalid move , Please Enter a valid");
            }
        }
        printBoard(board);
    }

    private static boolean haveOwn(char[][] board, char player) {
        for(int c = 0;c < board.length;c++){
            if(board[0][c] == player && board[1][c] == player && board[2][c] == player){
                return true;
            }
        }
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player){
            return true;
        }
        if(board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }

    private static void printBoard(char[][] board) {
        for(int r = 0;r < board.length;r++){
            for (int c = 0; c < board[0].length; c++) {
                System.out.print(board[r][c] + " | ");
            }
            System.out.println();
        }
    }
}
