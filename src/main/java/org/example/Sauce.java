package org.example;

public class Sauce {
    private String name;

    public Sauce(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public double getPrice() {
        return 0.0;
    }

    @Override
    public String toString() {
        return name;
    }
}
