import java.util.ArrayList;
import java.util.List;

public class Park {

    private List<Attraction> attractions = new ArrayList<>();

    public class Attraction {
        private String name;
        private String workingTime;
        private double price;

        public Attraction(String name, String workingTime, double price) {
            this.name = name;
            this.workingTime = workingTime;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Аттракцион: " + name
                    + " | Время: " + workingTime
                    + " | Цена: " + price);
        }
    }

    public void addAttraction(String name, String workingTime, double price) {
        attractions.add(new Attraction(name, workingTime, price));
    }

    public void printAttractions() {
        for (Attraction attraction : attractions) {
            attraction.printInfo();
        }
    }

}