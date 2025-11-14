package org.example;

public class RegularTopping extends Topping {
    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public double getPrice(TacoSize size) {
        return 0.0;
    }
}
