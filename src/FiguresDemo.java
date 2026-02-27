public class FiguresDemo {
    public static void run() {
        Figure[] figures = new Figure[] {
                new Circle(5, "Red", "Black"),
                new Rectangle(4, 7, "Green", "White"),
                new Triangle(3, 4, 5, "Blue", "Yellow")
        };

        for (Figure f : figures) {
            f.printInfo();
        }
    }
}