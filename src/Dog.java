public class Dog extends Animal {

    private static int dogsCount = 0;

    private static final int RUN_LIMIT = 500;
    private static final int SWIM_LIMIT = 10;

    public Dog(String name) {
        super(name);
        dogsCount++;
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
        if (distance <= 0) {
            System.out.println(name + " не плывёт (некорректная дистанция).");
            return;
        }
        if (distance <= SWIM_LIMIT) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не смог проплыть " + distance + " м. (лимит " + SWIM_LIMIT + " м.)");
        }
    }

    public static int getDogsCount() {
        return dogsCount;
    }
}