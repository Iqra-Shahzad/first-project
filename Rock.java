import java.util.Scanner;
import java.util.Random;
public class Rock {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        boolean check = true;
        while (check) {
            int compNum = rand.nextInt(3);
            String compPlay;

            switch (compNum) {
                case 0: compPlay = "R"; break;
                case 1: compPlay = "P"; break;
                default: compPlay = "S"; break;
            }

            System.out.print("Enter your play (R, P, S): ");
            String userPlay = scan.next().toUpperCase();

            String compName = compNum == 0 ? "Rock" : compNum == 1 ? "Paper" : "Scissors";
            System.out.println("Computer play is " + compName);

            if (userPlay.equals(compPlay)) {
                System.out.println("It's a tie!");
            }
            else if (userPlay.equals("R")) {
                if (compPlay.equals("S")) {
                    System.out.println("Rock crushes scissors, you win!");
                } else {
                    System.out.println("Paper covers rock, you lose!");
                }
            }
            else if (userPlay.equals("P")) {
                if (compPlay.equals("R")) {
                    System.out.println("Paper covers rock, you win!");
                } else {
                    System.out.println("Scissors cut paper, you lose!");
                }
            }
            else if (userPlay.equals("S")) {
                if (compPlay.equals("P")) {
                    System.out.println("Scissors cut paper, you win!");
                } else {
                    System.out.println("Rock crushes scissors, you lose!");
                }
            }
            else {
                System.out.println("Invalid input!");
            }
//check
            System.out.print("Do you want to  Play again? (Y/N): ");
            String again = scan.next().toUpperCase();

            if (again.equals("N")) {
                check = false;
                System.out.println("exit!");
            }
        }
        scan.close();
    }
}