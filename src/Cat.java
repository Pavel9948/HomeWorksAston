public class Cat extends Animal {

    private static int catsCount = 0;

    private static final int RUN_LIMIT = 200;

    private boolean isFull;

    public Cat(String name) {
        super(name);
        catsCount++;
        this.isFull = false;
    }

    @Override
    public void run(int distance) {
        if (distance <= 0) {
            System.out.println(name + " не бежит (некорректная дистанция).");
            return;
        }
        if (distance <= RUN_LIMIT) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м. (лимит " + RUN_LIMIT + " м.)");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int amount) {
        if (isFull) {
            System.out.println(name + " уже сыт.");
            return;
        }

        boolean eaten = bowl.tryEat(amount);
        if (eaten) {
            isFull = true;
            System.out.println(name + " поел " + amount + " еды и теперь сыт ✅");
        } else {
            System.out.println(name + " не поел (в миске мало еды).");
        }
    }

    public boolean isFull() {
        return isFull;
    }

    public static int getCatsCount() {
        return catsCount;
    }
}