package women__saftey__system;

import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
 
public class PanicButton {
    private int pressCount = 0;
private Guardian child;
    private  Guardian parent;
    private EmergencyAlertSystem alertSystem;
    private LocalDate lastTipDate = null;
private String cachedTip = null;


    public PanicButton(Guardian child, Guardian parent, EmergencyAlertSystem alertSystem) {
        this.child = child;
        this.parent = parent;
        this.alertSystem = alertSystem;
    }

    public void showPanicButton() {
    JFrame panicFrame = new JFrame("Emergency Tools");
    panicFrame.setSize(400, 250);
    panicFrame.setLayout(null);

    LocationDatabaseManager dbManager = new LocationDatabaseManager(); // ✅ Add this

    JButton panicButton = new JButton("Panic Button");
    panicButton.setBounds(50, 40, 120, 40);

    JButton safeZoneButton = new JButton("Safe Zones");
    safeZoneButton.setBounds(200, 40, 120, 40);

    JButton addSafeZoneButton = new JButton("Add Zone");
    addSafeZoneButton.setBounds(50, 100, 120, 40);

    JButton removeSafeZoneButton = new JButton("Remove Zone");
    removeSafeZoneButton.setBounds(200, 100, 120, 40);

    

    panicFrame.add(panicButton);
    panicFrame.add(safeZoneButton);
   
     
    SafeZoneImpl zone = new SafeZoneImpl();

    // ✅ Panic Button Action
    panicButton.addActionListener(e -> {
        pressCount++;
        if (pressCount == 2) {
            String alertMessage = child.getname() + " needs immediate help!";
            alertSystem.receiveAlert(parent.getParentphoneNumber(), alertMessage);
            dbManager.storeAlert(parent.getParentphoneNumber(), alertMessage); // ✅ Store in DB
            JOptionPane.showMessageDialog(panicFrame, "ALERT SENT to Parent: " + parent.getParentphoneNumber());
            pressCount = 0;
        } else {
            JOptionPane.showMessageDialog(panicFrame, "Panic button pressed " + pressCount + " time(s)");
        }
    });

    // ✅ SafeZone Button Action
    safeZoneButton.addActionListener(e -> {
        String location = JOptionPane.showInputDialog("Enter your current location:");
        if (location != null && !location.trim().isEmpty()) {
            // ✅ Store location in DB
            dbManager.storeLocation(parent.getParentphoneNumber(), location);

           if (zone.isInSafeZone(location)) {
    // Show safe message and log presence
    JOptionPane.showMessageDialog(panicFrame, "You are in a safe zone: " + location);
    zone.logPresence(parent.getParentphoneNumber(), location);
} else {
    // Send alert, store it, and notify user
    String alertMessage = child.getname() + " has left the safe zone: " + location;
    alertSystem.receiveAlert(parent.getParentphoneNumber(), alertMessage);
    dbManager.storeAlert(parent.getParentphoneNumber(), alertMessage);
    JOptionPane.showMessageDialog(null, "ALERT SENT to Parent: " + parent.getParentphoneNumber());
}

        }
   
}); panicFrame.setVisible(true);
    }
    
}