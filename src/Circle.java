public class Circle implements Figure {
    private double r;
    private String fill;
    private String border;

    public Circle(double r, String fill, String border) {
        this.r = r;
        this.fill = fill;
        this.border = border;
    }

    @Override
    public double area() {
        return Math.PI * r * r;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * r;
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