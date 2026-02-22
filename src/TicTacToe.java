
import java.util.Arrays;
import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];
    private static int moveCounter = 0;
    private static String symbol = "X";
    private static boolean gameOver = true;

    public static void main(String[] args){
        boolean running = true;
        Scanner scanner = new Scanner(System.in);

        do{
            if(gameOver){
                if(moveCounter > 0){
                    scanner.nextLine();
                    boolean choice = SafeInput.getYNConfirm(scanner,"Would you like to play again?");
                    if(!choice){
                        running = false;
                        break;
                    }
                }
                clearBoard();
                gameOver = false;
            }

            boolean waiting = true;

            int[] move = getMoves(scanner);
            moveCounter++;

            board[move[0]][move[1]] = symbol;
            display();

            if(moveCounter>=5){
                //Win possible

                boolean colWin = isColWin(symbol);
                boolean rowWin = isRowWin(symbol);
                boolean diaWin = isDiagonalWin(symbol);
                boolean tie = isTie();

                if(colWin || rowWin || diaWin){
                    if(symbol.equals("X")){
                        System.out.println("Player 1 wins!");
                    }else{
                        System.out.println("Player 2 wins!");
                    }
                    gameOver = true;
                }else if(tie){
                    System.out.println("Tie!");
                    gameOver = true;
                }
            }

            changeSymbol();

        }while(running);

        scanner.close();
    }

    private static void clearBoard(){
        moveCounter=0;
        symbol = "X";
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                board[i][j] = "";
            }
        }
    }

    private static void display() {
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                System.out.printf("| %-3s ", board[i][j]);
            }
            System.out.println("|");
        }
    }

    private static int[] getMoves(Scanner scanner){
        int[] moves = new int[2];

        boolean waiting = true;

        do{
            moves[0] = SafeInput.getRangedInt(scanner, "What is the row of your move? (" + symbol + ")", 1 , ROWS)-1;
            moves[1] = SafeInput.getRangedInt(scanner, "What is the column of your move? (" + symbol + ")", 1 , COLS)-1;

            boolean valid = isValidMove(moves[0],moves[1]);

            if(valid){
                waiting = false;
            }else{
                System.out.println("Invalid move!");
            }
        }while(waiting);

        return moves;
    }

    private static boolean isValidMove(int row, int col){
        return board[row][col].isEmpty();
    }

    private static boolean isColWin(String player){
        int strikes = 0;

        for(int i = 0; i < board[0].length; i++) {
            for(int j = 0; j < board.length; j++) {
                if(board[j][i].equals(player)){
                    strikes++;
                }
            }
            if(strikes>=3){
                return true;
            }
            strikes=0;
        }

        return false;
    }

    private static boolean isRowWin(String player){
        int strikes = 0;

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                if(board[i][j].equals(player)){
                    strikes++;
                }
            }
            if(strikes>=3){
                return true;
            }
            strikes=0;
        }

        return false;
    }

    private static boolean isDiagonalWin(String player){
        if(board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)){
            return true;
        }else if(board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)){
            return true;
        }

        return false;
    }

    private static boolean isTie(){
        int strikes = 0;

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                if(!board[i][j].isEmpty()){
                    strikes++;
                }
            }
        }
        return strikes >= 9;
    }

    private static void changeSymbol(){
        switch(symbol){
            case "X":
                symbol = "O";
                break;
            case "O":
                symbol = "X";
                break;
        }
    }
}
