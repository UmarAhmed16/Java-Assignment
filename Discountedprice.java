import java.util.Scanner;

public class Discountedprice {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter original selling price: ");
        double originalPrice = scanner.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = scanner.nextDouble();

        double discountAmount = (originalPrice * discountPercent) / 100;

        double discountedPrice = originalPrice - discountAmount;

        System.out.println("Discounted Selling Price = " + discountedPrice);

        scanner.close();
    }
}

