package org.example;

public abstract class Topping {
    protected String name;

    public Topping(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPrice(TacoSize size);


    @Override
    public String toString() {
        return name;
    }

}

