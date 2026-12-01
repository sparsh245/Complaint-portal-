
import java.util.ArrayList;
import java.util.Scanner;

class Complaint {
    int id;
    String name;
    String title;
    String description;
    String status;

    Complaint(int id, String name, String title, String description) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.description = description;
        this.status = "Pending";
    }

    void displayComplaint() {
        System.out.println("\nComplaint ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
        System.out.println("----------------------------");
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Complaint> complaints = new ArrayList<>();
    static int nextId = 101;

    // Submit complaint
    static void submitComplaint() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter complaint title: ");
        String title = sc.nextLine();

        System.out.print("Enter complaint description: ");
        String description = sc.nextLine();

        Complaint c = new Complaint(
            nextId++, name, title, description
        );

        complaints.add(c);

        System.out.println("\nComplaint submitted successfully!");
        System.out.println("Your Complaint ID: " + c.id);
    }

    // View all complaints
    static void viewComplaints() {
        if (complaints.isEmpty()) {
            System.out.println("\nNo complaints found.");
            return;
        }

        System.out.println("\n===== ALL COMPLAINTS =====");

        for (Complaint c : complaints) {
            c.displayComplaint();
        }
    }

    // Search complaint
    static void searchComplaint() {
        System.out.print("Enter Complaint ID: ");
        int id = readInt();

        for (Complaint c : complaints) {
            if (c.id == id) {
                c.displayComplaint();
                return;
            }
        }

        System.out.println("Complaint not found!");
    }

    // Update complaint status
    static void updateStatus() {
        System.out.print("Enter Complaint ID: ");
        int id = readInt();

        for (Complaint c : complaints) {
            if (c.id == id) {
                System.out.println("1. Pending");
                System.out.println("2. In Progress");
                System.out.println("3. Resolved");

                System.out.print("Select new status: ");
                int choice = readInt();

                switch (choice) {
                    case 1:
                        c.status = "Pending";
                        break;
                    case 2:
                        c.status = "In Progress";
                        break;
                    case 3:
                        c.status = "Resolved";
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        return;
                }

                System.out.println("Status updated successfully!");
                return;
            }
        }

        System.out.println("Complaint not found!");
    }

    // Delete complaint
    static void deleteComplaint() {
        System.out.print("Enter Complaint ID: ");
        int id = readInt();

        for (Complaint c : complaints) {
            if (c.id == id) {
                complaints.remove(c);
                System.out.println("Complaint deleted successfully!");
                return;
            }
        }

        System.out.println("Complaint not found!");
    }

    // Safe integer input
    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }

        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    // User menu
    static void userMenu() {
        while (true) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Submit Complaint");
            System.out.println("2. View All Complaints");
            System.out.println("3. Search Complaint");
            System.out.println("4. Back to Main Menu");

            System.out.print("Enter choice: ");
            int choice = readInt();

            switch (choice) {
                case 1:
                    submitComplaint();
                    break;
                case 2:
                    viewComplaints();
                    break;
                case 3:
                    searchComplaint();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Admin menu
    static void adminMenu() {
        System.out.print("Enter admin password: ");
        String password = sc.nextLine();

        if (!password.equals("admin123")) {
            System.out.println("Incorrect password!");
            return;
        }

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View All Complaints");
            System.out.println("2. Search Complaint");
            System.out.println("3. Update Complaint Status");
            System.out.println("4. Delete Complaint");
            System.out.println("5. Total Complaints");
            System.out.println("6. Logout");

            System.out.print("Enter choice: ");
            int choice = readInt();

            switch (choice) {
                case 1:
                    viewComplaints();
                    break;
                case 2:
                    searchComplaint();
                    break;
                case 3:
                    updateStatus();
                    break;
                case 4:
                    deleteComplaint();
                    break;
                case 5:
                    System.out.println(
                        "Total Complaints: " + complaints.size()
                    );
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n================================");
            System.out.println("     COMPLAINT BOX SYSTEM");
            System.out.println("================================");
            System.out.println("1. User");
            System.out.println("2. Admin");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {
                case 1:
                    userMenu();
                    break;

                case 2:
                    adminMenu();
                    break;

                case 3:
                    System.out.println("Thank you for using Complaint Box!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
