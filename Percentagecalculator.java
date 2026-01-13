import java.util.Scanner;

public class Percentagecalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter obtained marks: ");
        double obtainedMarks = scanner.nextDouble();

        System.out.print("Enter maximum marks: ");
        double maximumMarks = scanner.nextDouble();

        double percentage = (obtainedMarks / maximumMarks) * 100;
      
        System.out.println("Percentage = " + percentage + "%");

        scanner.close();
    }
}


    

