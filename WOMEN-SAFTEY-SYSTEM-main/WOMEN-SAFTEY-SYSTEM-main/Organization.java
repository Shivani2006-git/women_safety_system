package women__saftey__system;



public class Organization {
    private String name;
    private String contactNumber;
    private String email;

    // Constructor with internal exception handling
    public Organization(String name, String contactNumber, String email) {
        try {
            this.setName(name);
            this.setContactNumber(contactNumber);
            this.setEmail(email);
        } catch (IllegalArgumentException e) {
            System.out.println(" Error creating organization: " + e.getMessage());
        }
    }

    public Organization() {
        // Default constructor
    }

    // Setters with validation and use of 'this'
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Organization name cannot be empty.");
        }
        this.name = name;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Contact number cannot be empty.");
        }
        this.contactNumber = contactNumber;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address. Must contain '@'.");
        }
        this.email = email;
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public String getContactNumber() {
        return this.contactNumber;
    }

    public String getEmail() {
        return this.email;
    }

    // Method to display organization info with exception handling
    public void displayInfo() {
        try {
            System.out.println("Organization: " + this.name);
            System.out.println(" Contact: " + this.contactNumber);
            System.out.println(" Email: " + this.email);
        } catch (Exception e) {
            System.out.println(" Error displaying organization details: " + e.getMessage());
        } finally {
            System.out.println(" Organization details displayed.");
        }
    }
}