public class Main {
    public static void main(String[] args) {
        ComplaintManager manager = new ComplaintManager();
        UserMenu userMenu = new UserMenu(manager);
        AdminMenu adminMenu = new AdminMenu(manager);

        while (true) {
            System.out.println("\\n================================");
            System.out.println("       COMPLAINT BOX SYSTEM");
            System.out.println("================================");
            System.out.println("1. User");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = InputHelper.readInt();
            switch (choice) {
                case 1:
                    userMenu.showMenu();
                    break;
                case 2:
                    adminMenu.showMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using Complaint Box!");
                    InputHelper.closeScanner();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
