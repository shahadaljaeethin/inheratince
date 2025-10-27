package inhert;

public class Square extends Rectangle{
public Square(){super();}
public Square(double size){super(size,size);}
public Square(String color,boolean filled,double size){
super(color,filled,size,size);}
//------
public void setSize(double size){super.setLength(size); super.setWidth(size);}
public double getSize(){return super.getWidth();}
//-
public double getArea(){
//size^2
return getSize()*getSize();
}
public double getPerimeter(){
//4*width or 4*length
return 4*getSize();
}
public String toString(){return "Square with  size: "+super.getLength()+", subclass of "+super.toString();}
}
