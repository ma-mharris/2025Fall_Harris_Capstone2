package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("=== Welcome to TACO-TASTE&SEE ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();


            switch (choice) {
                case "1":
                    startOrder(scanner);
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for visiting TACO-TASTE&SEE!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void startOrder(Scanner scanner) {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println("=== Order Menu (TACO-TASTE&SEE) ===");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Taco taco = createTaco(scanner);
                    order.addTaco(taco);
                    System.out.println("Taco added successfully!");
                    break;
                case 2:
                    Drink drink = createDrink(scanner);
                    order.addDrink(drink);
                    System.out.println("Drink added successfully!");
                    break;
                case 3:
                    ChipsAndSalsa chips = createChips(scanner);
                    order.addChips(chips);
                    System.out.println("Chips & Salsa added successfully!");
                    break;
                case 4:
                    checkout(order);
                    ordering = false;
                    break;
                case 0:
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid option.");

            }
        }
    }

    private static Taco createTaco(Scanner scanner) {

        System.out.println("Select taco size:");
        for (TacoSize size : TacoSize.values()) {
            System.out.println(size.ordinal() + 1 + ") " + size + " ($" + size.getBasePrice() + ")");
        }
        int sizeChoice = scanner.nextInt() - 1;
        TacoSize selectedSize = TacoSize.values()[sizeChoice];
        scanner.nextLine();

        System.out.println("Select shell type:");
        for (TacoSize.Shell shell : TacoSize.Shell.values()) {
            System.out.println(shell.ordinal() + 1 + ") " + shell);
        }
        int shellChoice = scanner.nextInt() - 1;
        TacoSize.Shell selectedShell = TacoSize.Shell.values()[shellChoice];
        scanner.nextLine();
        Shell shellObj = new Shell(selectedShell.name());

        Taco taco = new Taco(selectedSize, shellObj);

        System.out.println("Add meat toppings (type 'done' to finish): carne asada, al pastor, carnitas, pollo, chorizo, pescado");
        while (true) {
            String meat = scanner.nextLine().trim();
            if (meat.equalsIgnoreCase("done")) break;
            taco.addTopping(new PremiumTopping(meat, 1.0, 2.0, 3.0)); // sample prices
            System.out.println(meat + " added.");
        }

        System.out.println("Add cheese toppings (type 'done' to finish): Queso Fresco, Oaxaca, Cotija, Cheddar");
        while (true) {
            String cheese = scanner.nextLine().trim();
            if (cheese.equalsIgnoreCase("done")) break;
            taco.addTopping(new PremiumTopping(cheese, 0.75, 1.5, 2.25));
            System.out.println(cheese + " added.");
        }

        System.out.println("Add regular toppings (type 'done' to finish): lettuce, cilantro, onions, tomatoes, jalapenos, radishes, pico de gallo, guacamole, corn");
        while (true) {
            String topping = scanner.nextLine().trim();
            if (topping.equalsIgnoreCase("done")) break;
            taco.addTopping(new RegularTopping(topping));
            System.out.println(topping + " added.");
        }

        System.out.println("Add sauces (type 'done' to finish): salsa verde, salsa roja, chipotle, habanero, mild, extra hot");
        while (true) {
            String sauce = scanner.nextLine().trim();
            if (sauce.equalsIgnoreCase("done")) break;
            taco.addSauce(new Sauce(sauce));
            System.out.println(sauce + " added.");
        }

        System.out.print("Would you like this taco deep fried? (yes/no): ");
        String deepFry = scanner.nextLine().trim();
        taco.setDeepFried(deepFry.equalsIgnoreCase("yes"));

        return taco;
    }

    private static Drink createDrink(Scanner scanner) {
        System.out.println("Select drink size:");
        for (DrinkSize size : DrinkSize.values()) {
            System.out.println(size.ordinal() + 1 + ") " + size + " ($" + size.getPrice() + ")");
        }
        int sizeChoice = scanner.nextInt() - 1;
        scanner.nextLine();
        DrinkSize selectedSize = DrinkSize.values()[sizeChoice];

        System.out.print("Enter drink flavor: ");
        String flavor = scanner.nextLine();

        return new Drink(selectedSize, flavor);
    }

    private static ChipsAndSalsa createChips(Scanner scanner) {
        System.out.print("Select salsa type (Mild, Medium, Hot): ");
        String salsaType = scanner.nextLine();
        return new ChipsAndSalsa(salsaType);
    }

    private static void checkout(Order order) {
        if (!order.isValidOrder()) {
            System.out.println("Invalid order: must include at least one taco, drink, or chips.");
            return;
        }

        System.out.println("\n=== Order Summary ===");
        System.out.println(order);
        System.out.println("Total: $" + String.format("%.2f", order.calculateTotal()));

        order.saveReceipt();
        System.out.println("Receipt saved.");
    }
}