public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle() {
        this(1.0);
    }

    public double getArea() {
        return this.radius * this.radius * Math.PI;
    }
    public static void main(String[] args) {
        Circle c1 = new Circle(10);
        System.out.println(c1.getArea());
    }
}
