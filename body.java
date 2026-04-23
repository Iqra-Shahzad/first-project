import java.util.Scanner;
public class body {
    public static void main(String[] args) {
        double weight ;
        double height;
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter weight in pounds ");
        weight = Sc.nextDouble();
        System.out.println("Enter height in inches ");
        height = Sc.nextDouble();
         double bmi = weight * 0.45359237 / (height * 0.0254 * height * 0.0254);
        System.out.println("Thw body mass index is" + bmi);
        Sc.close();
    }
}
