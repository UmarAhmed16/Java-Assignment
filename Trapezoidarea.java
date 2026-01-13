import java.util.Scanner;

public class Trapezoidarea {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter length of first parallel side (a): ");
        double a = scanner.nextDouble();

        System.out.print("Enter length of second parallel side (b): ");
        double b = scanner.nextDouble();

        System.out.print("Enter height (h): ");
        double h = scanner.nextDouble();

        double area = h * (a + b) / 2;

        System.out.println("Area of the trapezoid = " + area);

        scanner.close();
    }
}

