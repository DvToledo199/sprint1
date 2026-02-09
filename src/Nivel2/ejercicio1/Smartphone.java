package Nivel2.ejercicio1;

public class Smartphone extends Phone implements Camera, Clock {

    public Smartphone (String brand, String model) {
        super(brand,model);
    }

    @Override
    public void takePhoto() {
        System.out.println("Taking a photo");

    }
    @Override
    public void alarmActive() {
        System.out.println("The alarm is ringing");

    }
}