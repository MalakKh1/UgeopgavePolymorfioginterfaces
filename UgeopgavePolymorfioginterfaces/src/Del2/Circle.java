package Del2;

import static java.lang.Math.PI;

public class Circle implements Shape {
    int radius;


    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return PI * radius*radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * PI * radius;
    }


    public String toString(){
        return "Circle radius: " + radius;
    }

}
