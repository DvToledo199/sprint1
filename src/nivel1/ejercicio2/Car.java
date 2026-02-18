package nivel1.ejercicio2;

public class Car {
  private static final String BRAND = "Toyota";
  private static String model;
  private final int power;

  public Car(int power){
      this.power = power;
  }

  public static void brake (){
      System.out.println("The vehicle is braking.");
  }

  public void  accelerate (){
      System.out.println("The vehicle is accelerating.");
  }

    public static String getBrand()
    public static String getModel()
    public int getPower()
}
