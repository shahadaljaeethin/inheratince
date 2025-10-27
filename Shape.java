package inhert;

public class Shape {
private  String color;
private boolean filled;
//-
public Shape(){color="green"; filled=true;}
public Shape(String color,boolean filled){this.color=color; this.filled=filled;}
public String getColor(){return color;}
public boolean isFilled(){return filled;}
public void setColor(String color){this.color=color;}
public void setFilled(boolean filled){this.filled=filled;}
//---
public String isFilledmessage(){
if(filled) return "filled";  return "not filled";
}
public String toString(){return "a shape with the color "+color+", "+isFilledmessage();}
}
