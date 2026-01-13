import java.util.Scanner;

public class Originalprice {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter discounted selling price: ");
        double discountedPrice = scanner.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = scanner.nextDouble();

        double originalPrice = discountedPrice / (1 - discountPercent / 100);

        System.out.println("Original Selling Price = " + originalPrice);

        scanner.close();
    }
}

