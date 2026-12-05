public class Inheritance {

    private double width;
    private double height;

    Inheritance() {
    width = height = 0.0;
    }
    
    Inheritance (double w, double h) {
    width = w;
    height = h;
    }

    Inheritance (double x) {
    width = height = x;
    }

    double getWidth() { return width; }
    double getHeight() { return height; }
    void setWidth(double w) { width = w; }
    void setHeight(double h) { height = h; }

    void showDim() {
    System.out.println("Width and height are " +
    width + " and " + height);
    }
}
class Triangle extends Inheritance {

    private String style;

    Triangle() {

        super();

        style = "null";

    }

    Triangle(String s, double w, double h) {

        super(w, h);                        // call superclass constructor

        style = s;

    }

    Triangle(double x) {

        super(x);                        // call superclass constructor 

        style = "isosceles";

    }

     double area() {

        return getWidth() * getHeight() / 2;

    }

    void showStyle() {

        System.out.println("Triangle is " + style);

    }
}

class  ColorTriangle extends Triangle {

    private String color;

    ColorTriangle(String c, String s, double w, double h) {

        super(s, w, h);

        color = c;

    }

    String getColor() { return color; }

    void showColor() {

        System.out.println("Color is " + color);

    }
}

class Shapes {

public static void main ( String args[] ) {

ColorTriangle t1 = new ColorTriangle("Blue", "right", 8.0, 12.0);
ColorTriangle t2 = new ColorTriangle("Red", "isosceles", 2.0, 2.0);

System.out.println("Info for t1: ");

t1.showStyle();
t1.showDim();
t1.showColor();

System.out.println("Area is " + t1.area());

System.out.println();

System.out.println("Info for t2: ");

t2.showStyle();
t2.showDim();
t2.showColor();

System.out.println("Area is " + t2.area());

    }
}               