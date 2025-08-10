import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;

public class Shapes {
    public static void main(String[] args) {
        Shape circle = new Circle(8);
        Shape rectangle = new Rectangle(8, 6);

        System.out.println("Circle area: " + circle.area());
        System.out.println("Circle perimeter: " + circle.perimeter());
        System.out.println("Rectangle area: " + rectangle.area());
        System.out.println("Rectangle perimeter: " + rectangle.perimeter());
    }
}