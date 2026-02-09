package Nivel1.ejercicio1;

public class StringInstrument extends Instrument{

    public StringInstrument(String name, double price){
        super(name, price);
    }

    @Override
    public void play() {
        System.out.println("String instrument is playing.");
    }
}
