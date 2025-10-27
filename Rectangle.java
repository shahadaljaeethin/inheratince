package inhert;

public class Rectangle extends Shape{
private double length,width;

public Rectangle(){ length=1; width=1;}
public Rectangle(double length,double width){
super();
this.length=length; this.width=width;}

public Rectangle(String color,boolean filled,double length,double width){
 super(color,filled);
 this.length=length; this.width=width; }
//-------------
void setWidth(double width){this.width=width;}
void setLength(double length){this.length=length;}
double getWidth(){return width;}
double getLength(){return length;}
//---------
public double getPerimeter(){return 2*(length+width);}
public double getArea(){return length+width;}
//---
public String toString(){return "a Rectangle with width="+width+" length="+length+", which subclass of "+super.toString();}

}
