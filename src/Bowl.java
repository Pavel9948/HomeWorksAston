public class Bowl {
    private int food;

    public Bowl(int food) {
        if (food < 0) food = 0;
        this.food = food;
    }

    public int getFood() {
        return food;
    }

    public boolean tryEat(int amount) {
        if (amount <= 0) return false;
        if (food >= amount) {
            food -= amount;
            return true;
        }
        return false;
    }

    public void addFood(int amount) {
        if (amount <= 0) return;
        food += amount;
    }
}