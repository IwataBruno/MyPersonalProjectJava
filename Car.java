
public class Car {

    // this is atribut
    String model;

    public static void main(String[] args) {
        System.out.println("Ok");
    }

    // atibudted in value a parameter "model"
    public Car(String model) {
        // This is instance the car. Recevy a parameter recivedy for model
        this.model = model;
    }

    // Methods
    public void accelerate() {
        System.out.println("Accelerate!!" + this.model);

    }

    public String test() {
        System.out.println("Hello test.");
        return "hello";
    }
}
