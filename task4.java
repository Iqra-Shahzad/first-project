import java.util.Scanner;
public class task4 {

    public static void main(String[] args) {
        double F ;
        double C;
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter value");
    F = scan.nextDouble();
    C= (F-32.0) * (5.0/9.0);
    System.out.println("Result in celcius" + C);

    }
}