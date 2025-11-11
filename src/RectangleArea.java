public class RectangleArea {
    double length;
    double width;
    double area;

    RectangleArea(double length,double width){
        this.length=length;
        this.width=width;

        area=length*width;
        System.out.println("the area of the rectangle is "+area+" meter squarred.");
    }


}
