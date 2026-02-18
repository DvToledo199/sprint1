package nivel1.ejercicio1;

public abstract class Instrument {
    static {
        System.out.println("Instrument class loaded.");
    }

    private String name;
    private double price;

    public Instrument(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public abstract void play();

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
