import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Brand:");
        String brand = sc.nextLine();

        System.out.println("Enter Year:");
        int year = sc.nextInt();

        System.out.println("Enter Base Premium:");
        double base = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter Fuel Type:");
        String fuel = sc.nextLine();

        System.out.println("Is it Luxury? (true/false):");
        boolean luxury = sc.nextBoolean();

        Vehicle v = new Car(brand, year, base, fuel, luxury);

        System.out.println("\n--- Vehicle Insurance Details ---");
        v.displayDetails();
        System.out.println("Final Insurance Premium: " + v.calculatePremium());

        sc.close();
    }
}