public class Car extends Vehicle {
    private int doors;
    //constructor
    public Car(int doors,String brand, double speed){
        super(brand, speed);
        this.doors=doors;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Number of doors is"+ doors);
    }
    public static void main(String[] args){
        Vehicle v= new Vehicle("Tanaka", 440);
        Car c = new Car(4,"Lambo",500);
        v.displayInfo();
        c.displayInfo();
    }
}