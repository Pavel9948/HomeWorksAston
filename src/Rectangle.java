public class Rectangle implements Figure {
    private double a;
    private double b;
    private String fill;
    private String border;

    public Rectangle(double a, double b, String fill, String border) {
        this.a = a;
        this.b = b;
        this.fill = fill;
        this.border = border;
    }

    @Override
    public double area() {
        return a * b;
    }

    @Override
    public double perimeter() {
        return 2 * (a + b);
    }

    @Override
    public String fillColor() {
        return fill;
    }

    @Override
    public String borderColor() {
        return border;
    }
}