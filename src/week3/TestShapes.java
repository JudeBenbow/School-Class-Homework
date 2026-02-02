package week3;

public class TestShapes {
    public static void main(String[] args) {
        Circle c = new Circle(5.0);
        System.out.println(c);
        System.out.println("Area of Circle = " + c.getArea());

        Cylinder cyl = new Cylinder(c, 10.0);
        System.out.println(cyl);
        System.out.println("Volume of Cylinder = " + cyl.getVolume());
    }
}
