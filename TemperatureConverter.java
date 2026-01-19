import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Temperature Conversion Program");
        System.out.println("Choose the original unit:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");

        System.out.print("Enter your choice (1/2/3): ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature value: ");
        double temp = sc.nextDouble();

        double celsius, fahrenheit, kelvin;

        switch (choice) {
            case 1: // Celsius
                celsius = temp;
                fahrenheit = (celsius * 9 / 5) + 32;
                kelvin = celsius + 273.15;
                break;

            case 2: // Fahrenheit
                fahrenheit = temp;
                celsius = (fahrenheit - 32) * 5 / 9;
                kelvin = celsius + 273.15;
                break;

            case 3: // Kelvin
                kelvin = temp;
                celsius = kelvin - 273.15;
                fahrenheit = (celsius * 9 / 5) + 32;
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.println("\nConverted Temperatures:");
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit);
        System.out.println("Kelvin: " + kelvin);

        sc.close();
    }
}