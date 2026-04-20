import java.util.Random;

public class PlayerSetup {
    public static void main(String[] args) {

        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        String currentPlayer;
        char player1Symbol;
        char player2Symbol;

        if (toss == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = "Player 2";
            player1Symbol = 'X';
            player2Symbol = 'O';
        }

        System.out.println("Toss Result: " + currentPlayer + " starts first!");
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
    }
}