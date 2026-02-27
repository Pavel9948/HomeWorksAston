public class Main {
    public static void main(String[] args) {

        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);

        productsArray[1] = new Product("iPhone 16 Pro", "10.09.2025",
                "Apple Inc.", "USA", 6999, false);

        productsArray[2] = new Product("Xiaomi 15", "20.01.2025",
                "Xiaomi", "China", 3299, true);

        productsArray[3] = new Product("PlayStation 5", "12.11.2020",
                "Sony", "Japan", 2199, false);

        productsArray[4] = new Product("MacBook Air M3", "15.03.2024",
                "Apple Inc.", "USA", 5999, true);

        for (Product product : productsArray) {
            product.printInfo();
        }

        System.out.println("===== PARK =====");
        Park park = new Park();
        park.addAttraction("Колесо обозрения", "10:00-22:00", 12.5);
        park.addAttraction("Американские горки", "12:00-21:00", 18.0);
        park.addAttraction("Автодром", "11:00-20:00", 9.0);

        park.printAttractions();
    }
}


