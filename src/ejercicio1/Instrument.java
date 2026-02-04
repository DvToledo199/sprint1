package ejercicio1;

public abstract class Instrument {
    static {
        System.out.printf("Instrument class loaded");
    }
    private String name;
    private double price;

    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
    }


    public abstract void play();
}
