public class Complaint {
    private int id;
    private String name;
    private String title;
    private String description;
    private String status;

    public Complaint(int id, String name, String title, String description) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.description = description;
        this.status = "Pending";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void displayComplaint() {
        System.out.println("\\nComplaint ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
        System.out.println("----------------------------");
    }
}
