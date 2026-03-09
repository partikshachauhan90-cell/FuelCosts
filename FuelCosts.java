import java.util.Scanner;

/**
 * Lab 06 - Task 2: Fuel Costs
 * Inputs: gallons in tank, miles per gallon, price per gallon
 * Use do-while loops for validation
 * Output: cost to drive 100 miles, total distance car can travel
 */
public class FuelCosts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double gallons;
        do {
            System.out.print("Enter gallons in tank: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
            gallons = scanner.nextDouble();
        } while (gallons <= 0);

        double mpg;
        do {
            System.out.print("Enter miles per gallon: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
            mpg = scanner.nextDouble();
        } while (mpg <= 0);

        double pricePerGallon;
        do {
            System.out.print("Enter price per gallon: $");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
            pricePerGallon = scanner.nextDouble();
        } while (pricePerGallon < 0);

        double gallonsFor100Miles = 100.0 / mpg;
        double costFor100Miles = gallonsFor100Miles * pricePerGallon;
        double totalDistance = gallons * mpg;

        System.out.printf("%nCost to drive 100 miles: $%.2f%n", costFor100Miles);
        System.out.printf("Total distance car can travel: %.2f miles%n", totalDistance);

        scanner.close();
    }
}
