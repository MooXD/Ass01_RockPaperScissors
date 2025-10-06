import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playerAMove;
        String playerBMove;
        String playAgainChoice;

        do {
            do {
                System.out.print("Player A, enter your move (R, P, or S): ");
                playerAMove = in.nextLine();
            } while (!playerAMove.equalsIgnoreCase("R") &&
                    !playerAMove.equalsIgnoreCase("P") &&
                    !playerAMove.equalsIgnoreCase("S"));

            do {
                System.out.print("Player B, enter your move (R, P, or S): ");
                playerBMove = in.nextLine();
            } while (!playerBMove.equalsIgnoreCase("R") &&
                    !playerBMove.equalsIgnoreCase("P") &&
                    !playerBMove.equalsIgnoreCase("S"));

            if (playerAMove.equalsIgnoreCase(playerBMove)) {
                if (playerAMove.equalsIgnoreCase("R")) {
                    System.out.println("Rock vs Rock it's a Tie!");
                } else if (playerAMove.equalsIgnoreCase("P")) {
                    System.out.println("Paper vs Paper it's a Tie!");
                } else {
                    System.out.println("Scissors vs Scissors it's a Tie!");
                }
            } else if (playerAMove.equalsIgnoreCase("R") && playerBMove.equalsIgnoreCase("S")) {
                System.out.println("Rock breaks Scissors, Player A wins!");
            } else if (playerAMove.equalsIgnoreCase("P") && playerBMove.equalsIgnoreCase("R")) {
                System.out.println("Paper covers Rock, Player A wins!");
            } else if (playerAMove.equalsIgnoreCase("S") && playerBMove.equalsIgnoreCase("P")) {
                System.out.println("Scissors cuts Paper, Player A wins!");
            } else if (playerBMove.equalsIgnoreCase("R") && playerAMove.equalsIgnoreCase("S")) {
                System.out.println("Rock breaks Scissors, Player B wins!");
            } else if (playerBMove.equalsIgnoreCase("P") && playerAMove.equalsIgnoreCase("R")) {
                System.out.println("Paper covers Rock, Player B wins!");
            } else if (playerBMove.equalsIgnoreCase("S") && playerAMove.equalsIgnoreCase("P")) {
                System.out.println("Scissors cuts Paper, Player B wins!");
            }

            System.out.print("Play again? [Y/N]: ");
            playAgainChoice = in.nextLine();

        } while (playAgainChoice.equalsIgnoreCase("Y"));
    }
}