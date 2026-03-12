package Del2;

public class Main {
    public static void main(String[] args) {

        PaintJob job = new PaintJob("Stue");

        job.addSurface(new Rectangle(4, 2));
        job.addSurface(new Rectangle(4, 2));
        job.addSurface(new Rectangle(4, 5));

        job.addDeduction(new Rectangle(1, 2));
        job.addDeduction(new Circle(1));

        job.printSummary();

       /* Shape shape1 = new Circle(15);
        System.out.println(shape1);

        Shape shape2 = new Rectangle(10,15);
        System.out.println(shape2);

        Shape shape3 = new Triangle(5,10,15);
        System.out.println(shape3);

        */
    }
}
