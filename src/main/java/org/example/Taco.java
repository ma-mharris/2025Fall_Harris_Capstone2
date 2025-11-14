package org.example;

import java.util.ArrayList;
import java.util.List;

public class Taco {
    private TacoSize size;
    private Shell shell;
    private List<Topping> toppings;
    private List<Sauce> sauces;
    private boolean deepFried;

    public Taco(TacoSize size, Shell shell) {
        this.size = size;
        this.shell = shell;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.deepFried = false;
    }
    public void addTopping(Topping topping) {
        if (topping != null) {
            toppings.add(topping);
        }
    }
    public void addSauce (Sauce sauce) {
        if (sauce != null) {
            sauces.add(sauce);
        }
    }
    public void setDeepFried(boolean deepFried) {
        this.deepFried = deepFried;
    }
    public double getPrice(){
        double basePrice = size.getBasePrice();
        for (Topping topping : toppings) {
            basePrice += topping.getPrice(size);
        }
        return basePrice;
    }
    public Shell getShell() {
        return shell;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public List<Sauce> getSauces() {
        return sauces;
    }

    public boolean isDeepFried() {
        return deepFried;
    }

    @Override
    public String toString() {
        return size + " Taco (" + shell + ") " +
                (deepFried ? "[Deep Fried]" : "") +
                " - $" + String.format("%.2f", getPrice());
    }

    public String getSize() {
        return size.name();

    }
}
