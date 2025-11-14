package org.example;

public class ChipsAndSalsa {
    private String salsaType;
    private static final double PRICE = 1.50;

    public ChipsAndSalsa(String salsaType){
        this.salsaType = salsaType;
    }
    public String getSalsaType(){
        return salsaType;
    }

    public double getPrice() {
        return PRICE;
    }

    @Override
    public String toString() {
        return "Chips and " + salsaType + " Salsa ($" + PRICE + ")";
    }

}
