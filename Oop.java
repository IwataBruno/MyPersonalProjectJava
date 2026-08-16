public class Oop{

    public static void main(String[] args) {
        //Created a isntance the type car
        Car myCar = new Car("CHR");
        Car myCar2 = new Car("Toyota");

        myCar.accelerate();
        myCar2.accelerate();    
        
    }
}

//Construtor eh um metodo especial de uma clase. Pois ele eh chamado sempre
//um objeto dessa classe for criado.

//Atributos
class Car{

    //this is atribut
    String model;

    //atibudted in value a parameter "model"
    public Car(String model){
        //This is instance the car. Recevy a parameter recivedy for model
        this.model = model;
    }

//Methods
public void accelerate(){
    System.out.println("Accelerate!!"+ this.model);
}

}