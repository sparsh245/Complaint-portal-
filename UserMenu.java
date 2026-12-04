public class UserMenu {
    private ComplaintManager manager;

    public UserMenu(ComplaintManager manager) {
        this.manager = manager;
    }

    private void submitComplaint() {
        String name = InputHelper.readString("Enter your name: ");
        String title = InputHelper.readString("Enter complaint title: ");
        String description = InputHelper.readString("Enter complaint description: ");

        Complaint complaint = manager.submitComplaint(name, title, description);
        System.out.println("\\nComplaint submitted successfully!");
        System.out.println("Your Complaint ID: " + complaint.getId());
    }

    public void showMenu() {
        while (true) {
            System.out.println("\\n===== USER MENU =====");
            System.out.println("1. Submit Complaint");
            System.out.println("2. View All Complaints");
            System.out.println("3. Search Complaint");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = InputHelper.readInt();
            switch (choice) {
                case 1: submitComplaint(); break;
                case 2: manager.viewComplaints(); break;
                case 3:
                    int id = readComplaintId();
                    manager.searchComplaint(id);
                    break;
                case 4: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private int readComplaintId() {
        System.out.print("Enter Complaint ID: ");
        return InputHelper.readInt();
    }
}
