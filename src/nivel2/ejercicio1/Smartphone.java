package nivel2.ejercicio1;

public class Smartphone extends Phone implements Camera, Clock {

    public Smartphone(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void takePhoto() {
        System.out.println("The smartphone is taking a photo.");

    }

    @Override
    public void ringAlarm() {
        System.out.println("The smartphone alarm is ringing.");

    }
}