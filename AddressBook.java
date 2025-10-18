import java.util.*;

class Contact {
    String name;
    String phone;
    String email;
    String address;

    // Constructor
    public Contact(String name, String phone, String email, String address) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    // Display Contact Information
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
        System.out.println("------------------------------");
    }
}

public class AddressBook {

    private static List<Contact> contacts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("==== Address Book ====");
            System.out.println("1. Add a Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Update a Contact");
            System.out.println("4. Delete a Contact");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    updateContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    // Add a new contact
    private static void addContact() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        contacts.add(new Contact(name, phone, email, address));
        System.out.println("Contact added successfully!");
    }

    // View all contacts
    private static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
        } else {
            for (Contact contact : contacts) {
                contact.display();
            }
        }
    }

    // Update an existing contact
    private static void updateContact() {
        System.out.print("Enter the name of the contact you want to update: ");
        String nameToUpdate = scanner.nextLine();
        Contact contactToUpdate = findContact(nameToUpdate);

        if (contactToUpdate == null) {
            System.out.println("Contact not found.");
            return;
        }

        System.out.print("Enter new Phone Number: ");
        contactToUpdate.phone = scanner.nextLine();
        System.out.print("Enter new Email: ");
        contactToUpdate.email = scanner.nextLine();
        System.out.print("Enter new Address: ");
        contactToUpdate.address = scanner.nextLine();

        System.out.println("Contact updated successfully!");
    }

    // Delete a contact
    private static void deleteContact() {
        System.out.print("Enter the name of the contact you want to delete: ");
        String nameToDelete = scanner.nextLine();
        Contact contactToDelete = findContact(nameToDelete);

        if (contactToDelete == null) {
            System.out.println("Contact not found.");
            return;
        }

        contacts.remove(contactToDelete);
        System.out.println("Contact deleted successfully!");
    }

    // Find a contact by name
    private static Contact findContact(String name) {
        for (Contact contact : contacts) {
            if (contact.name.equalsIgnoreCase(name)) {
                return contact;
            }
        }
        return null;
    }
}
