package Nivel1.ejercicio2;

public class Main {
    public static void main(String[] args){


        // llamamos a brake sin crear ningun coche
        Car.brake();

        // creamos un coche para poder llamar a acelerate

        Car c1 = new Car(200);

        c1.accelerate();

    }
}
