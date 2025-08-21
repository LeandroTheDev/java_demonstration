import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database db = new Database();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Contact Agenda ---");
            System.out.println("1. Add contact");
            System.out.println("2. List contacts");
            System.out.println("3. Remove contact");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    db.addContact(new Contact(name, phone, email));
                    break;
                case 2:
                    List<Contact> contacts = db.getContacts();
                    for (Contact c : contacts)
                        System.out.println(c);
                    break;
                case 3:
                    System.out.print("ID of contact to remove: ");
                    int id = sc.nextInt();
                    db.removeContact(id);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}