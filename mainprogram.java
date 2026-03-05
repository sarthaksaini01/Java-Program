interface Drawable{
    void draw();
    double area();
}
class Circle implements Drawable {
    private double radius;
    public Circle(double radius){
        this.radius=radius;
    }
    public void draw() {
        System.out.println("Drawing Circle with radius:"+radius);
    }
    public double area() {
        return Math.PI*radius*radius;
    }
}
class Rectangle implements Drawable {
    private Double length,width;
    public Rectangle(double length,double width) {
        this.length=length;
        this.width=width;
    }
    public void draw() {
        System.out.println("Drawing Rectangle with length"+length+"and width"+width);
    }
        public double area() {
        return length*width;
}
    }
public class mainprogram{
public static void main(String[] args) {
Drawable circle = new Circle(5.0);
Drawable rectangle = new Rectangle(4.0,6.0);
circle.draw();
System.out.println("The area of circle"+circle.area());
rectangle.draw();
System.out.println("Then area of Rectangle"+rectangle.area());
    }

}
