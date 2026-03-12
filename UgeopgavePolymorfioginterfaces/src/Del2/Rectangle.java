package Del2;

public class Rectangle implements Shape {

    int width;
    int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }


    @Override
    public double getArea() {
        return height * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }


    public String toString() {
        return "Rectangle: \n" + "width: " + width + ", height: " + height;
    }

}
