package org.example;

public class PremiumTopping extends Topping {
    private double singlePrice;
    private double platePrice;
    private double burritoPrice;

    public PremiumTopping(String name, double single, double plate, double burrito) {
        super(name);
        this.singlePrice = single;
        this.platePrice = plate;
        this.burritoPrice = burrito;
    }

    @Override
    public double getPrice(TacoSize size) {
        switch (size) {
            case SINGLE:
                return singlePrice;
            case THREE_TACO_PLATE:
                return platePrice;
            case BURRITO:
                return burritoPrice;
            default:
                return 0.0;
        }
    }
}
