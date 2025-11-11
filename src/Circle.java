

public class Circle {
double radius;
double area;
double circumference;

Circle(double radius){
    this.radius=radius;

    }

double getArea(double radius){
    area = Math.PI*Math.pow(radius,2);
    //System.out.println("the area of a circle with radius= "+radius+" is "+area+" meter squared.");
    return area;
}

double getCircumference(double radius){
    circumference=2*Math.PI*radius;

    return circumference;
}

void Display(){
    System.out.println("the radius of our circle is: "+radius+" meter(s).");
    System.out.println("The area of our circle is: "+area+" meter squared.");
    System.out.println("the circumference of our circle is "+circumference+" meters");

}
//public static void main(String[] args){
//    Circle myRing= new Circle(12);
//
//    myRing.getArea(myRing.radius);
//    myRing.getCircumference(myRing.radius);
//
//    myRing.Display();
//
//}

}
