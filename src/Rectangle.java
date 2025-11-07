public class Rectangle extends Shape{
    double length;
    double width;

    Rectangle(double width, double length){
        this.width= width;
        this.length= length;
    }
    public double area(){
        return length*width;
    }
}
