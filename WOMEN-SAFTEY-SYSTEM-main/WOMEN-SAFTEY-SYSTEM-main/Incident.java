/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */import java.time.LocalDateTime;
public class Incident {
     private String description;
    private String location;
    private LocalDateTime timestamp;

    // Constructor
    public Incident(String description, String location) {
        this.description = description;
        this.location = location;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Method to display incident details
    public void displayIncidentDetails() {
        System.out.println("Incident: " + description);
        System.out.println(" Location: " + location);
        System.out.println(" Time: " + timestamp);
    }
}



