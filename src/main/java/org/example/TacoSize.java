package org.example;

public enum TacoSize {
    SINGLE,
    THREE_TACO_PLATE,
    BURRITO;

    public double getBasePrice(){
        switch (this){
            case SINGLE: return 3.50;
            case THREE_TACO_PLATE: return 9.00;
            case BURRITO: return 8.50;
            default: return 0;
        }
    }
    public enum Shell{
        CORN,
        FLOUR,
        HARD_SHELL,
        BOWL;
    }
}

