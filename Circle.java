package inhert;

public class Circle extends Shape {
private double radius;
public Circle(){
super(); //give them initial value.
radius=1;}
public Circle(double radius){this.radius=radius;}
public Circle(String color, boolean filled,double radius){
super(color,filled);
this.radius=radius;}
//---
public void setRadius(double radius){this.radius=radius;}
public double getRadius() {return radius;}
//--
public double getArea(){
//pi*r^2
return 3.14*(radius*radius);
}
public double getPerimeter(){
//2*pi*radious
return (3.14*radius*2);
}
//overwrite parents
public String toString(){return "Circle with radius: "+radius+", which is subclass of "+super.toString();}

}
