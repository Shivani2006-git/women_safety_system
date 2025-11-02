/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package women__saftey__system;



import java.awt.CardLayout;
import java.io.IOException;
import java.util.Random;
import java.util.List;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;


public class WOMEN__SAFTEY__SYSTEM {

    private static EmergencyAlertSystem alertSystem = new EmergencyAlertSystem();

    public static void main(String[] args) throws IOException {
        alertSystem.guardians = alertSystem.loadGuardiansFromFile();
     
        SwingUtilities.invokeLater(() -> {
            WOMEN__SAFTEY__SYSTEM  system= new WOMEN__SAFTEY__SYSTEM();
            system.createDashboard();
        });
    }

    public static void createDashboard() {
        JFrame frame = new JFrame("Women Safety System");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        
        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        // ---------------- Welcome Panel ----------------
        JPanel welcomePanel = new JPanel(null);
        welcomePanel.setBackground(new Color(255, 204, 204));

        JLabel welcomeLabel = new JLabel("Welcome to Women Safety System", SwingConstants.CENTER);
        welcomeLabel.setBounds(50, 40, 300, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JButton nextButton = new JButton("Next");
        nextButton.setBounds(150, 100, 100, 30);

        welcomePanel.add(welcomeLabel);
        welcomePanel.add(nextButton);

        // ---------------- Role Selection Panel ----------------
        JPanel rolePanel = new JPanel(null);
        rolePanel.setBackground(new Color(255, 204, 204));

        JLabel roleLabel = new JLabel("Select Role:");
        roleLabel.setBounds(50, 30, 100, 30);
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        String[] roles = {"Parent", "Child"};
        JComboBox<String> roleDropdown = new JComboBox<>(roles);
        roleDropdown.setBounds(150, 30, 120, 30);

        JButton startButton = new JButton("Start");
        startButton.setBounds(120, 80, 100, 30);

        rolePanel.add(roleLabel);
        rolePanel.add(roleDropdown);
        rolePanel.add(startButton);

        // ---------------- Add Panels to CardLayout ----------------
        mainPanel.add(welcomePanel, "Welcome");
        mainPanel.add(rolePanel, "RoleSelection");

        // ---------------- Button Actions ----------------
        nextButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "RoleSelection");
            frame.setTitle("Women Safety System - Role Selection");
        });

        startButton.addActionListener(e -> {
            String selectedRole = (String) roleDropdown.getSelectedItem();
            handleUserAuthentication(selectedRole);
            frame.dispose(); // Close the dashboard
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }

   
    private static void handleUserAuthentication(String role) {
        JFrame frame = new JFrame("User Authentication");
        frame.setSize(350, 300);
        frame.setLayout(null);
        JLabel nameLabel = new JLabel("Enter Name:");
        nameLabel.setBounds(30, 30, 120, 30);
        JTextField nameField = new JTextField();
        nameField.setBounds(140, 30, 150, 30);

        JLabel phoneLabel = new JLabel("Enter Your Phone No:");
        phoneLabel.setBounds(30, 70, 150, 30);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(140, 70, 150, 30);

        JLabel otherPhoneLabel = new JLabel(role.equals("Parent") ? "Child Phone No:" : "Parent Phone No:");
        otherPhoneLabel.setBounds(30, 110, 150, 30);
        JTextField otherPhoneField = new JTextField();
        otherPhoneField.setBounds(140, 110, 150, 30);

        JButton proceedButton = new JButton("Proceed");
        proceedButton.setBounds(120, 150, 100, 30);
        proceedButton.addActionListener(e -> {
            String name = nameField.getText();
            String phone = phoneField.getText();
            String otherPhone = otherPhoneField.getText();

            Guardian existing = alertSystem.findGuardianByPhone(phone);
            if (existing != null) {
                JOptionPane.showMessageDialog(frame, "Welcome back, " + existing.getname() + "!");
                loginUser(existing);
            } else {
                if (role.equals("Child")) {
                    Guardian parent = alertSystem.findGuardianByPhone(otherPhone);
                    if (parent == null) {
                        JOptionPane.showMessageDialog(frame, "Parent not found. Register parent first.");
                        return;
                    }
                }
                String username = name.toLowerCase().replaceAll("\\s", "") + new Random().nextInt(1000);
                String password = "pass" + new Random().nextInt(9999);
                Guardian newGuardian = new Guardian(name, phone, username, password, role, otherPhone);
                alertSystem.addGuardian(newGuardian);
                alertSystem.saveGuardiansToFile();
                JOptionPane.showMessageDialog(frame, "Registered Successfully\nUsername: " + username + "\nPassword: " + password);
                loginUser(newGuardian);
            }
            frame.dispose();
        });

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(phoneLabel);
        frame.add(phoneField);
        frame.add(otherPhoneLabel);
        frame.add(otherPhoneField);
        frame.add(proceedButton);
        frame.setVisible(true);
    }

  private static void loginUser(Guardian guardian) {
    JFrame loginFrame = new JFrame("Login");
    loginFrame.setSize(400, 250);
    loginFrame.setLayout(null);

    JLabel userLabel = new JLabel("Username:");
    userLabel.setBounds(30, 30, 100, 30);
    JTextField usernameField = new JTextField();
    usernameField.setBounds(140, 30, 200, 30);

    JLabel passLabel = new JLabel("Password:");
    passLabel.setBounds(30, 70, 100, 30);
    JPasswordField passwordField = new JPasswordField();
    passwordField.setBounds(140, 70, 200, 30);

    JButton loginButton = new JButton("Login");
    loginButton.setBounds(140, 120, 100, 30);

    loginFrame.add(userLabel);
    loginFrame.add(usernameField);
    loginFrame.add(passLabel);
    loginFrame.add(passwordField);
    loginFrame.add(loginButton);

    loginButton.addActionListener(e -> {
        String enteredUsername = usernameField.getText();
        String enteredPassword = new String(passwordField.getPassword());
        if (guardian.login(enteredUsername, enteredPassword)) {
            JOptionPane.showMessageDialog(loginFrame, "Login Successful! Welcome, " + guardian.getname());
            if ("Parent".equals(guardian.getrole())) {
                openParentInterface(guardian);
            } else {
                openChildInterface(guardian);
            }
            loginFrame.dispose();
        } else {
            JOptionPane.showMessageDialog(loginFrame, "Wrong credentials. Try again.");
        }
    });
        loginFrame.add(userLabel);
        loginFrame.add(usernameField);
        loginFrame.add(passLabel);
        loginFrame.add(passwordField);
        loginFrame.add(loginButton);
        loginFrame.setVisible(true);
    }

     
   private static void openParentInterface(Guardian parent) {
    JFrame parentFrame = new JFrame("Parent Dashboard");
    parentFrame.setSize(400, 400);
    parentFrame.setLayout(null);
    parentFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Buttons
    JButton inboxButton = new JButton("Inbox");
       inboxButton.setBounds(50, 50, 280, 30);

// Add ActionListener
  inboxButton.addActionListener(e -> {
    String phoneNumber = parent.getParentphoneNumber(); // get child's phone number

    if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
        JOptionPane.showMessageDialog(parentFrame, "Phone number is missing or invalid.");
        return;
    }

    // Ask user which type of logs they want to view
    String[] options = {"Location", "Alert"};
    int choice = JOptionPane.showOptionDialog(
        parentFrame,
        "What would you like to view?",
        "Inbox Options",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
    );

    if (choice == JOptionPane.CLOSED_OPTION) return; // if dialog closed
      
    LocationDatabaseManager dbManager = new LocationDatabaseManager();
        parent.getParentphoneNumber();
    if (choice == 0) { // Location
        String locationData = dbManager.retrieveLocations(phoneNumber);
        if (locationData == null || locationData.trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentFrame, "No location logs found for this phone number.");
            return;
        }

        

        JOptionPane.showMessageDialog(
            parentFrame,
            locationData,
            "Location Logs",
            JOptionPane.INFORMATION_MESSAGE
        );

    } else if (choice == 1) { // Alert
        String alertData = dbManager.retrieveAlerts(phoneNumber);
        if (alertData == null || alertData.trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentFrame, "No alerts found for this phone number.");
            return;
        }

        // Show alerts in a simple message dialog
        JOptionPane.showMessageDialog(
            parentFrame,
            alertData,
            "Alerts from Child",
            JOptionPane.WARNING_MESSAGE
        );
    }
});

  
    JButton childDetailsButton = new JButton("Child Details");
    childDetailsButton.setBounds(50, 100, 120, 30);
    childDetailsButton.addActionListener(e -> alertSystem.showChildDetails(parent.getParentphoneNumber()));

    JButton reportIncidentButton = new JButton("Report Incident");
    reportIncidentButton.setBounds(180, 100, 150, 30);
    reportIncidentButton.addActionListener(e -> alertSystem.reportIncident(parentFrame, parent));

    JButton viewMessageButton = new JButton("View Child Messages");
    viewMessageButton.setBounds(50, 150, 280, 30);
    viewMessageButton.addActionListener(e -> {
        List<String> messages = DATABASE.getMessagesByPhone(parent.getParentphoneNumber());
        if (messages.isEmpty()) {
            JOptionPane.showMessageDialog(parentFrame, "No messages found.");
        } else {
            StringBuilder sb = new StringBuilder("Messages:\n");
            for (String msg : messages) {
                sb.append("- ").append(msg).append("\n");
            }
            JOptionPane.showMessageDialog(parentFrame, sb.toString());
        }
    });

    JButton orgButton = new JButton("Display Organization Info");
    orgButton.setBounds(50, 200, 280, 30);
    orgButton.addActionListener(e -> alertSystem.displayOrganizationInfoButton(parentFrame));

     JButton backButton = new JButton("Back to Main Menu");
        backButton.setBounds(50, 240, 280, 30);
            
       backButton.addActionListener(e -> {
    parentFrame.dispose();                  
    createDashboard();  
});

    parentFrame.add(inboxButton);
    parentFrame.add(childDetailsButton);
    parentFrame.add(reportIncidentButton);
    parentFrame.add(viewMessageButton);
    parentFrame.add(orgButton);
    parentFrame.add(backButton);

    // Show frame only after all components are added
    parentFrame.setVisible(true);

   }
        
        private static void openChildInterface(Guardian child) {
    Guardian parent = alertSystem.findGuardianByPhone(child.getLinkedPhone());
    if (parent != null) {
        JFrame childFrame = new JFrame("Child Dashboard");
        childFrame.setSize(450, 340);
        childFrame.setLayout(null);
        childFrame.getContentPane().setBackground(new Color(211, 211, 211));
        childFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Optional for safety

        JButton panicButton = new JButton("Open Panic Tools");
        panicButton.setBounds(120, 30, 180, 40);
        panicButton.addActionListener(e -> new PanicButton(child, parent, alertSystem).showPanicButton());

        JButton showTipsButton = new JButton("Show All Tips");
        showTipsButton.setBounds(120, 90, 180, 40);
        showTipsButton.addActionListener(e -> showAllTips());

        JButton writeMessageButton = new JButton("Write Message to Parent");
        writeMessageButton.setBounds(120, 150, 180, 40);

        JTextField messageField = new JTextField();
        messageField.setBounds(60, 200, 300, 30);
        messageField.setToolTipText("Enter your message here");

        writeMessageButton.addActionListener(e -> {
            String username = child.getname(); // Assuming Guardian has getname()
            String phoneNumber = parent.getParentphoneNumber();
            String message = messageField.getText();
            if (message.isEmpty()) {
                JOptionPane.showMessageDialog(childFrame, "Please enter a message.");
            } else {
                DATABASE.insertMessageIntoDatabase(phoneNumber, message);
                JOptionPane.showMessageDialog(childFrame, "Message sent to parent.");
                messageField.setText(""); // Clear field after sending
            }
        });

        // ✅ Back to Main Menu Button
        JButton backButton = new JButton("Back to Main Menu");
        backButton.setBounds(120, 240, 180, 30);
              // Re-open main menu (you need to implement this method)
       backButton.addActionListener(e -> {
    childFrame.dispose();                  // Close the child interface window
    createDashboard();  // Replace with the actual class name
});

        childFrame.add(panicButton);
        childFrame.add(showTipsButton);
        childFrame.add(writeMessageButton);
        childFrame.add(messageField);
        childFrame.add(backButton);
        childFrame.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(null, "No parent linked to this child.");
    }
}


    private static void showAllTips() {
        DailyTipFitcher tipFetcher = new DailyTipFitcher();
        List<String> tips = tipFetcher.getAllTips();

        if (tips.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No tips found in the database.");
        } else {
            StringBuilder message = new StringBuilder("Motivational Tips:\n");
            for (String tip : tips) {
                message.append("- ").append(tip).append("\n");
            }
            JOptionPane.showMessageDialog(null, message.toString());
        }
    }}
  
      