public class Rectangle extends Shape {
    private double length;
    private double width;


    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;

    }

    @Override
    public double getCircumference() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length*width;
    }
}
