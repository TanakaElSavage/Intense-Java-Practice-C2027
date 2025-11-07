public class Main {
    public static void main(String[] args){
        Shape[] shapes= {new Circle(5), new Rectangle(5,7)};
        for(Shape i:shapes){
            System.out.println("Area = "+i.area());
        }
    }
}
