package Nivel1.ejercicio1;

public abstract class Instrument {
    static {
        System.out.printf("Instrument class loaded.\n");
    }
    private String name;
    private double price;

    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
    }


    public abstract void play();
}
