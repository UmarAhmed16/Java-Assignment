import java.util.Scanner;

public class Wattcalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter voltage (Volts): ");
        double voltage = scanner.nextDouble();

        System.out.print("Enter current (Amperes): ");
        double current = scanner.nextDouble();

        double watts = voltage * current;

        System.out.println("Power Consumption = " + watts + " Watts");

        scanner.close();
    }
}

