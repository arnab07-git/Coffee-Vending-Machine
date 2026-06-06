import java.util.Scanner;

public class code {
    private static final String[] COFFEE_TYPES = {"Espresso", "Americano", "Latte", "Cappuccino"};
    private static final double[] PRICES = {1.50, 2.00, 2.50, 3.00};
    private static final int[] STOCK = {10, 10, 10, 10};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1:
                    sellCoffee(scanner);
                    break;
                case 2:
                    displayStock();
                    break;
                case 3:
                    refillStock(scanner);
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the coffee vending machine.");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("Welcome to Arnab kar's Coffee Vending Machine");
        System.out.println("1. Buy coffee");
        System.out.println("2. View stock");
        System.out.println("3. Refill stock");
        System.out.println("4. Exit");
    }

    private static void sellCoffee(Scanner scanner) {
        System.out.println("Available coffees:");
        for (int i = 0; i < COFFEE_TYPES.length; i++) {
            System.out.printf("%d. %s - $%.2f (%d available)%n", i + 1, COFFEE_TYPES[i], PRICES[i], STOCK[i]);
        }
        int coffeeChoice = readInt(scanner, "Choose coffee type: ");

        if (coffeeChoice < 1 || coffeeChoice > COFFEE_TYPES.length) {
            System.out.println("Invalid coffee selection.");
            return;
        }

        int index = coffeeChoice - 1;
        if (STOCK[index] <= 0) {
            System.out.println("Sorry, that coffee is out of stock.");
            return;
        }

        double price = PRICES[index];
        System.out.printf("Selected %s. Price: $%.2f%n", COFFEE_TYPES[index], price);
        double payment = readDouble(scanner, "Insert money: $");

        if (payment < price) {
            System.out.println("Insufficient money. Transaction canceled.");
            return;
        }

        STOCK[index]--;
        double change = payment - price;
        System.out.printf("Dispensing %s... Enjoy!%n", COFFEE_TYPES[index]);
        if (change > 0) {
            System.out.printf("Please take your change: $%.2f%n", change);
        }
    }

    private static void displayStock() {
        System.out.println("Current stock:");
        for (int i = 0; i < COFFEE_TYPES.length; i++) {
            System.out.printf("%s: %d cups%n", COFFEE_TYPES[i], STOCK[i]);
        }
    }

    private static void refillStock(Scanner scanner) {
        System.out.println("Refill stock for each coffee type.");
        for (int i = 0; i < COFFEE_TYPES.length; i++) {
            int amount = readInt(scanner, String.format("Add cups for %s: ", COFFEE_TYPES[i]));
            if (amount > 0) {
                STOCK[i] += amount;
            }
        }
        System.out.println("Stock refilled.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            scanner.nextLine();
            System.out.println("Please enter a valid number.");
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            }
            scanner.nextLine();
            System.out.println("Please enter a valid amount.");
        }
    }
}

