package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Taco> tacos;
    private List<Drink> drinks;
    private List<ChipsAndSalsa> chipsAndSalsas;
    private boolean isCompleted;

    public Order() {
        this.tacos = new ArrayList<>();
        this.drinks = new ArrayList<>();
        this.chipsAndSalsas = new ArrayList<>();
        this.isCompleted = false;

    }

    public void addTaco(Taco taco) {
        if (taco != null) {
            this.tacos.add(taco);
        }
    }

    public void addDrink(Drink drink) {
        if (drink != null) {
            this.drinks.add(drink);
        }
    }

    public void addChips(ChipsAndSalsa chipsAndSalsa) {
        if (chipsAndSalsa != null) {
            chipsAndSalsas.add(chipsAndSalsa);
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Taco taco : tacos) {
            total += taco.getPrice();
        }
        for (Drink drink : drinks) {
            total += drink.getPrice();
        }
        for (ChipsAndSalsa chips : chipsAndSalsas) {
            total += chips.getPrice();
        }
        return total;
    }

    public boolean isValidOrder() {
        if (tacos.isEmpty()) {
            return !tacos.isEmpty() || !drinks.isEmpty() || !chipsAndSalsas.isEmpty();
        }
        return true;
    }
    public void saveReceipt() {
        String timestamp = new java.text.SimpleDateFormat("yyyyMMdd-HHmmss").format(new java.util.Date());
        String filename = "receipts/" + timestamp + ".txt";
        try {java.io.File dir = new java.io.File("receipts");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            try (java.io.PrintWriter out = new java.io.PrintWriter(filename)) {
                out.println("=== TACO-TASTE&SEE Receipt ===");
                out.println("Date/Time: " + timestamp);
                out.println();

                if (!tacos.isEmpty()) {
                    out.println("Tacos:");
                    for (Taco taco : tacos) {
                        out.println(" - " + taco.getSize() + " Taco (" + taco.getShell() + ")");
                        if (taco.isDeepFried()) {
                            out.println("   Deep Fried");
                        }
                        if (!taco.getToppings().isEmpty()) {
                            out.println("   Toppings: " + taco.getToppings());
                        }
                        if (!taco.getSauces().isEmpty()) {
                            out.println("   Sauces: " + taco.getSauces());
                        }
                        out.println("   Price: $" + String.format("%.2f", taco.getPrice()));
                        out.println();
                    }
                }

                if (!drinks.isEmpty()) {
                    out.println("Drinks:");
                    for (Drink drink : drinks) {
                        out.println(" - " + drink.getSize() + " " + drink.getFlavor() +
                                " ($" + String.format("%.2f", drink.getPrice()) + ")");
                    }
                    out.println();
                }

                if (!chipsAndSalsas.isEmpty()) {
                    out.println("Chips & Salsa:");
                    for (ChipsAndSalsa chips : chipsAndSalsas) {
                        out.println(" - " + chips.getSalsaType() +
                                " ($" + String.format("%.2f", chips.getPrice()) + ")");
                    }
                    out.println();
                }


                out.println("Total: $" + String.format("%.2f", calculateTotal()));
                out.println("Completed: " + isCompleted);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
    }

    public void completeOrder() {
        this.isCompleted = true;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public List<Taco> getTacos() {
        return tacos;
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public List<ChipsAndSalsa> getChipsAndSalsas() {
        return chipsAndSalsas;
    }

    @Override
    public String toString() {
        return "Order{" +
                "tacos=" + tacos.size() +
                ", drinks=" + drinks.size() +
                ", chipsAndSalsas=" + chipsAndSalsas.size() +
                ", total=$" + String.format("%.2f", calculateTotal()) +
                ", completed=" + isCompleted +
                '}';
    }
}
