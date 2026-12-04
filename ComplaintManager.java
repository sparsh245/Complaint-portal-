import java.util.ArrayList;

public class ComplaintManager {
    private ArrayList<Complaint> complaints = new ArrayList<>();
    private int nextId = 101;

    public Complaint submitComplaint(String name, String title, String description) {
        Complaint complaint = new Complaint(nextId++, name, title, description);
        complaints.add(complaint);
        return complaint;
    }

    public void viewComplaints() {
        if (complaints.isEmpty()) {
            System.out.println("\\nNo complaints found.");
            return;
        }
        System.out.println("\\n===== ALL COMPLAINTS =====");
        for (Complaint complaint : complaints) {
            complaint.displayComplaint();
        }
    }

    public Complaint findComplaint(int id) {
        for (Complaint complaint : complaints) {
            if (complaint.getId() == id) return complaint;
        }
        return null;
    }

    public void searchComplaint(int id) {
        Complaint complaint = findComplaint(id);
        if (complaint == null) {
            System.out.println("Complaint not found!");
        } else {
            complaint.displayComplaint();
        }
    }

    public boolean updateComplaintStatus(int id, int choice) {
        Complaint complaint = findComplaint(id);
        if (complaint == null) return false;

        switch (choice) {
            case 1: complaint.setStatus("Pending"); break;
            case 2: complaint.setStatus("In Progress"); break;
            case 3: complaint.setStatus("Resolved"); break;
            default: return false;
        }
        return true;
    }

    public boolean deleteComplaint(int id) {
        Complaint complaint = findComplaint(id);
        if (complaint == null) return false;
        complaints.remove(complaint);
        return true;
    }

    public int getTotalComplaints() {
        return complaints.size();
    }
}
