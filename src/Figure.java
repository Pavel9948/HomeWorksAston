public interface Figure {
    double area();
    double perimeter();

    String fillColor();
    String borderColor();

    default void printInfo() {
        System.out.println(getClass().getSimpleName()
                + " | P=" + perimeter()
                + " | S=" + area()
                + " | fill=" + fillColor()
                + " | border=" + borderColor());
    }
}