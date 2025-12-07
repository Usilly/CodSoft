import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Task_4 {

    // Predefined exchange rates (Base: 1 Unit)
    // These are sample rates for the assignment (not real-time)
    static Map<String, Double> rates = new HashMap<>();

    static {
        rates.put("USD", 1.0);        // Base currency
        rates.put("INR", 83.20);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.79);
        rates.put("JPY", 151.10);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CURRENCY CONVERTER =====");

        // Show available currencies
        System.out.println("Available currencies: USD, INR, EUR, GBP, JPY");

        // Step 1: Currency Selection
        System.out.print("Enter the base currency (FROM): ");
        String from = sc.next().toUpperCase();

        System.out.print("Enter the target currency (TO): ");
        String to = sc.next().toUpperCase();

        // Validate selection
        if (!rates.containsKey(from) || !rates.containsKey(to)) {
            System.out.println("Invalid currency selection!");
            return;
        }

        // Step 2: Exchange Rate (from predefined table)
        double fromRate = rates.get(from);
        double toRate = rates.get(to);

        // Step 3: Amount Input
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        // Step 4: Currency Conversion
        double result = (amount / fromRate) * toRate;

        // Step 5: Display Result
        System.out.printf("\n%.2f %s = %.2f %s\n", amount, from, result, to);

        sc.close();
    }
}
