public class Vehicle {
    private String brand;
    private double speed;
    //constructor
    public Vehicle(String brand, double speed){
        this.brand= brand;
        this.speed=speed;
    }
    //Methods
    public void displayInfo(){
        System.out.println("The brand of the vehicle is :"+ brand);
        System.out.println("The speed of the vehicle is "+ speed);
    }
}
