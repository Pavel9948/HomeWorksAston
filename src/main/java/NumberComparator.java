public class NumberComparator {

    public String compare(int first, int second) {
        if (first > second) {
            return "Первое число больше второго";
        } else if (first < second) {
            return "Первое число меньше второго";
        } else {
            return "Числа равны";
        }
    }
}