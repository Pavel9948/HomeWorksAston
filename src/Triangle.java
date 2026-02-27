public class Triangle implements Figure {
    private double a, b, c;
    private String fill;
    private String border;

    public Triangle(double a, double b, double c, String fill, String border) {
        if (!isValid(a, b, c)) {
            throw new IllegalArgumentException("Невозможный треугольник: " + a + "," + b + "," + c);
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.fill = fill;
        this.border = border;
    }

    private boolean isValid(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0
                && a + b > c
                && a + c > b
                && b + c > a;
    }

    @Override
    public double area() {
        double p = perimeter() / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double perimeter() {
        return a + b + c;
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