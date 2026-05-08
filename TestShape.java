package s3;

abstract class Shape{
   abstract double area();
   abstract double perimeter();
}

class Rectangle extends Shape{
  private double length;
   private double width;

 public Rectangle(double length,double width){
   this.length=length;
   this.width=width;
    }
 double area(){
    return length*width;
  }
 double perimeter(){
  return 2*(length+width);
 }
}
class Circle extends Shape{
  private double radius;

 public Circle(double radius){
   this.radius=radius;   }

 double area(){
        return 3.14*radius*radius; }

    double perimeter(){
        return 2*3.14*radius; } }

class TestShape{
    public static void main(String[] args){
    Rectangle r=new Rectangle(5,3);
    Circle c=new Circle(4);

 System.out.println("Rectangle Area: "+r.area());
 System.out.println("Rectangle Perimeter: "+r.perimeter());
 System.out.println("Circle Area: "+c.area());
 System.out.println("Circle Perimeter: "+c.perimeter());
  }
}