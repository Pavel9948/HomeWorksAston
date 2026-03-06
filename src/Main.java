import java.util.List;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "111-111");
        phoneBook.add("Петров", "222-222");
        phoneBook.add("Иванов", "333-333");
        phoneBook.add("Сидоров", "444-444");
        phoneBook.add("Иванов", "555-555");

        printPhones("Иванов", phoneBook.get("Иванов"));
        printPhones("Петров", phoneBook.get("Петров"));
        printPhones("Сидоров", phoneBook.get("Сидоров"));
        printPhones("Смирнов", phoneBook.get("Смирнов"));
    }

    public static void printPhones(String surname, List<String> phones) {
        System.out.println("Фамилия: " + surname);

        if (phones.isEmpty()) {
            System.out.println("Номера не найдены");
        } else {
            for (String phone : phones) {
                System.out.println(phone);
            }
        }

        System.out.println();
    }
}