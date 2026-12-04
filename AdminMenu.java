public class AdminMenu {
    private ComplaintManager manager;
    private static final String ADMIN_PASSWORD = "admin123";

    public AdminMenu(ComplaintManager manager) {
        this.manager = manager;
    }

    public void showMenu() {
        String password = InputHelper.readString("Enter admin password: ");
        if (!password.equals(ADMIN_PASSWORD)) {
            System.out.println("Incorrect password!");
            return;
        }

        while (true) {
            System.out.println("\\n===== ADMIN MENU =====");
            System.out.println("1. View All Complaints");
            System.out.println("2. Search Complaint");
            System.out.println("3. Update Complaint Status");
            System.out.println("4. Delete Complaint");
            System.out.println("5. Total Complaints");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int choice = InputHelper.readInt();
            switch (choice) {
                case 1:
                    manager.viewComplaints();
                    break;
                case 2:
                    manager.searchComplaint(readComplaintId());
                    break;
                case 3:
                    updateStatus();
                    break;
                case 4:
                    if (manager.deleteComplaint(readComplaintId()))
                        System.out.println("Complaint deleted successfully!");
                    else
                        System.out.println("Complaint not found!");
                    break;
                case 5:
                    System.out.println("Total Complaints: " + manager.getTotalComplaints());
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private int readComplaintId() {
        System.out.print("Enter Complaint ID: ");
        return InputHelper.readInt();
    }

    private void updateStatus() {
        int id = readComplaintId();
        System.out.println("1. Pending");
        System.out.println("2. In Progress");
        System.out.println("3. Resolved");
        System.out.print("Select new status: ");
        int statusChoice = InputHelper.readInt();

        if (manager.updateComplaintStatus(id, statusChoice)) {
            System.out.println("Status updated successfully!");
        } else {
            System.out.println("Invalid choice or complaint not found!");
        }
    }
}
