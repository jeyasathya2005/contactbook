import java.util.*;

public class ContactBook {
    static class Contact {
        String name;
        String phone;

        Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }

        public String toString() {
            return name + " - " + phone;
        }
    }

    private static final List<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Welcome to Java Contact Book!");

        while (true) {
            System.out.println("\nOptions: [1] Add [2] Search [3] List All [0] Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = scanner.nextLine();
                    contacts.add(new Contact(name, phone));
                    System.out.println("Contact added!");
                    break;

                case "2":
                    System.out.print("Search name: ");
                    String query = scanner.nextLine().toLowerCase();
                    System.out.println("Results:");
                    contacts.stream()
                        .filter(c -> c.name.toLowerCase().contains(query))
                        .forEach(System.out::println);
                    break;

                case "3":
                    System.out.println("All Contacts:");
                    contacts.forEach(System.out::println);
                    break;

                case "0":
                    System.out.println(" Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
