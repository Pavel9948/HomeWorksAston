public class Main {
    public static void main(String[] args) {

        Dog dogBobik = new Dog("Бобик");
        Cat catBarsik = new Cat("Барсик");

        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(5);
        dogBobik.swim(20);

        catBarsik.run(150);
        catBarsik.run(250);
        catBarsik.swim(3);

        System.out.println();
        System.out.println("Всего животных: " + Animal.getAnimalsCount());
        System.out.println("Всего собак: " + Dog.getDogsCount());
        System.out.println("Всего котов: " + Cat.getCatsCount());

        System.out.println("\n===== КОТЫ И МИСКА =====");
        Cat[] cats = new Cat[] {
                new Cat("Мурзик"),
                new Cat("Рыжик"),
                new Cat("Снежок")
        };

        Bowl bowl = new Bowl(20);
        System.out.println("Еды в миске: " + bowl.getFood());

        int[] appetites = {15, 10, 5};

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl, appetites[i]);
            System.out.println("Еды осталось: " + bowl.getFood());
        }

        System.out.println("\nСытость котов:");
        for (Cat c : cats) {
            System.out.println(c.name + " сыт? " + (c.isFull() ? "Да" : "Нет"));
        }

        System.out.println("\nДобавим еды в миску (+20)...");
        bowl.addFood(20);
        System.out.println("Еды в миске: " + bowl.getFood());

        for (int i = 0; i < cats.length; i++) {
            if (!cats[i].isFull()) {
                cats[i].eat(bowl, appetites[i]);
            }
        }

        System.out.println("\nСытость котов после добавления еды:");
        for (Cat c : cats) {
            System.out.println(c.name + " сыт? " + (c.isFull() ? "Да" : "Нет"));
        }

        System.out.println("\n===== FIGURES =====");
        FiguresDemo.run();
    }
}