package inhert;

public class Main {
public static void main(String[] args) {
    Shape shape1 = new Shape("Red", true);
    Shape shape2 = new Shape();
    Shape shape3 = new Shape("black", false);
//-
    Circle circle1 = new Circle(3.9);
    Circle circle2 = new Circle("Yellow", true, 14);
    Circle circle3 = new Circle();
//-
    Rectangle rectangle1 = new Rectangle();
    Rectangle rectangle2 = new Rectangle("Blue", false, 4, 8);
    Rectangle rectangle3 = new Rectangle(3, 6);
//-
    Square square1 = new Square(3);
    Square square2 = new Square("Purple", false, 4);
    Square square3 = new Square();
//===========================================
    System.out.println("----------------\n"+shape1);
    System.out.println(shape2);
    System.out.println(shape3+"\n----------------");
    //-------------------------
    System.out.println(circle1);
    System.out.println(circle2);
    System.out.println(circle3+"\n----------------");
    //---------------------------
    System.out.println(rectangle1);
    System.out.println(rectangle2);
    System.out.println(rectangle3+"\n----------------");
    //----------------------------
    System.out.println(square1);
    System.out.println(square2);
    System.out.println(square3+"\n----------------");
//==================================================================
System.out.println("a Rectangle area is: "+rectangle2.getArea());
System.out.println("its perimeter is: "+rectangle2.getPerimeter());
System.out.println("a Circle area is: "+circle1.getArea());
System.out.println("its area is: "+circle1.getPerimeter());
System.out.println("its radios is: "+circle1.getRadius());
System.out.println("a Square size is: "+square1.getSize()+", and its are is: "+square1.getArea()+", and its perimeter is: "+square1.getPerimeter());

System.out.println("now lets use setters to update objects' value");
System.out.println(" radios before: "+circle2.getRadius());
circle2.setRadius(500);
System.out.println(" radios after set to 500 : "+circle2.getRadius());


}
}
