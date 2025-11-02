/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */


import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.util.ArrayList;
import java.util.List;




public class EmergencyAlertSystem extends SafeZone {

    List<Guardian> guardians;
    private static final String GUARDIANS_FILE = "guardians.txt";
    private Organization incidentReportingOrganization; // New: For incident reporting
  

    public EmergencyAlertSystem() {
        this.guardians = new ArrayList<>();
        // Initialize a dummy organization for incident reporting
        this.incidentReportingOrganization = new Organization("Emergency Services Inc.", "123-456-7890", "info@emergencyservices.com");
        
     }

    // Method to load guardians from file
    @SuppressWarnings("unchecked")
    public List<Guardian> loadGuardiansFromFile() throws FileNotFoundException, IOException {
        File file = new File(GUARDIANS_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile(); // Create the file if it doesn't exist
                System.out.println("Created new guardians file: " + GUARDIANS_FILE);
            } catch (IOException e) {
                System.err.println("Error creating guardians file: " + e.getMessage());
            }
        }
        FileInputStream fis=null;
        ObjectInputStream ois=null;
         
        try  { fis =new FileInputStream("GUARDIANS_FILE");
              ois= new ObjectInputStream(fis);
            return (List<Guardian>) ois.readObject();
            
        } catch (EOFException e) {
            // This means the file is empty, return an empty list
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading guardians: " + e.getMessage());
            return new ArrayList<>();
        }
    finally{
            try{
                if(ois !=null){
                    ois.close();
                }
                if(fis!=null){
                    fis.close();
                }
                
            }
            catch(Exception e){
                System.out.println("error closing file :" +e.getMessage());
            }
        }
}

    // Method to save guardians to file
    public void saveGuardiansToFile() {
        FileOutputStream fos=null;
        ObjectOutputStream oos =null;
        try  {   fos =new FileOutputStream("GUARDIANS_FILE");
              oos = new ObjectOutputStream(fos); 
                oos.writeObject(guardians);
        } catch (Exception e) {
            System.out.println("Error saving guardians: " + e.getMessage());
        }
     finally{
            try{
                if(oos  !=null){
                oos.close();
            }
                if(fos !=null){
                    fos.close();
                }
            }
            catch(Exception e){
                System.out.println("error closing file:"+ e.getMessage());
            }
        }
            
        }

    public void addGuardian(Guardian guardian) {
        guardians.add(guardian);
        saveGuardiansToFile();
    }

    public Guardian findGuardianByPhone(String phoneNumber) {
    for (Guardian guardian : guardians) {
        if (guardian.getParentphoneNumber().equals(phoneNumber)) {
            return guardian; // Found the matching guardian
        }
    }
    return null; // No guardian with that phone number found
}


    public void sendMessage(String recipientPhone, String message) {
        System.out.println("Sending message to " + recipientPhone + ": " + message);
        // In a real application, this would integrate with an SMS gateway or similar
        JOptionPane.showMessageDialog(null, "Message sent to " + recipientPhone + ":\n" + message);
    }

    public void showInbox(String phoneNumber) {
        // This is a placeholder. In a real app, you'd retrieve messages for this phone number.
        JOptionPane.showMessageDialog(null, "Inbox for " + phoneNumber + ":\nNo new messages.");
    }

    public void showChildDetails(String parentPhoneNumber) {
        // Find all children linked to this parent
        List<Guardian> children = new ArrayList<>();
        for (Guardian guardian : guardians) {
            if ("Child".equals(guardian.getrole()) && parentPhoneNumber.equals(guardian.getLinkedPhone())) {
                children.add(guardian);
            }
        }

        if (children.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No children linked to this parent.");
            return;
        }

        String details = "Children linked to " + parentPhoneNumber + ":\n";

// Loop through each child and build the details string
for (Guardian child : children) {
    String childName = child.getname();
    String childPhone = child.getParentphoneNumber();

    details += "Name: " + childName + ", Phone: " + childPhone + "\n";
}

// Show the details in a popup message
JOptionPane.showMessageDialog(null, details);
    }

    // Method to handle incident reporting (new)
     void reportIncident(JFrame parentFrame, Guardian reporter) {
    // Create a dialog window
    JDialog dialog = new JDialog(parentFrame, "Report Incident", true);
    dialog.setSize(350, 250);
    dialog.setLayout(null); // using absolute positioning
    dialog.setLocationRelativeTo(parentFrame);

    // Description label and text area
    JLabel descLabel = new JLabel("Description:");
    descLabel.setBounds(30, 30, 100, 25);
    dialog.add(descLabel);

    JTextArea descArea = new JTextArea();
    descArea.setLineWrap(true);
    descArea.setWrapStyleWord(true);
    JScrollPane descScroll = new JScrollPane(descArea);
    descScroll.setBounds(140, 30, 150, 60);
    dialog.add(descScroll);

    // Location label and input field
    JLabel locLabel = new JLabel("Location:");
    locLabel.setBounds(30, 100, 100, 25);
    dialog.add(locLabel);

    JTextField locField = new JTextField();
    locField.setBounds(140, 100, 150, 25);
    dialog.add(locField);

    // Submit button with action listener
    JButton submitButton = new JButton("Submit Report");
    submitButton.setBounds(100, 150, 150, 30);
    dialog.add(submitButton);

    submitButton.addActionListener(e -> {
        String description = descArea.getText().trim();
        String location = locField.getText().trim();

        // Check for empty fields
        if (description.isEmpty() || location.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Please enter both description and location.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create incident and simulate report
        Incident incident = new Incident(description, location);
        reportToOrganization(incident, reporter);

        JOptionPane.showMessageDialog(dialog, "Incident reported successfully!\nThank you!");
        dialog.dispose(); // close the dialog
    });

    dialog.setVisible(true); // show the dialog
}


    // Simulate reporting to an organization
    private void reportToOrganization(Incident incident, Guardian reporter) {
    // Print report header
    System.out.println("\n--- Incident Reported to Organization ---");

    // Print reporter's name and phone number
    String reporterName = reporter.getname();
    String reporterPhone = reporter.getParentphoneNumber();
    System.out.println("Reported by: " + reporterName + " (" + reporterPhone + ")");

    // Show details of the incident
    incident.displayIncidentDetails();

    // Show organization info
    incidentReportingOrganization.displayInfo();

    // Print report footer
    System.out.println("-----------------------------------------\n");

    // Note: In a real application, this data would be sent to the organization's system
}



public void receiveAlert(String parentPhoneNumber, String alertMessage) {
    Guardian parent = findGuardianByPhone(parentPhoneNumber);
    if (parent != null) {
        sendMessage(parentPhoneNumber, alertMessage);
        System.out.println("Alert sent to parent (" + parentPhoneNumber + "): " + alertMessage);
    } else {
        System.out.println("Parent with phone number " + parentPhoneNumber + " not found.");
    }
    }

    @Override
    public void addSafeZone(String zone) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void removeSafeZone(String zone) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    public void displayOrganizationInfoButton(JFrame parentFrame) {
        String info = """
                      Organization Info:
                      Name: """ + incidentReportingOrganization.getName() + "\n"
                + "Contact: " + incidentReportingOrganization.getContactNumber() + "\n"
                + "Email: " + incidentReportingOrganization.getEmail();

        JOptionPane.showMessageDialog(parentFrame, info, "Organization Details", JOptionPane.INFORMATION_MESSAGE);
                } 
}