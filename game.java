import java.util.Random;
import java.util.Scanner;

public class game {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Random rand = new Random();
    System.out.println("enter number");
    int user = sc.nextInt();
    int C_num = rand.nextInt(5)+ 1;
    int sum = user + C_num;
    System.out.println("THIS IS USER NUMBER " + user);
    System.out.println("THIS IS COMPUTER NUMBER " + C_num);
    System.out.println("SUM IS : " + sum);
    if(sum%2==0)
    {
        System.out.println(" Even Wins ");
    }
    else{
        System.out.println("Odd Wins");
    }
    sc.close();
    }
}
