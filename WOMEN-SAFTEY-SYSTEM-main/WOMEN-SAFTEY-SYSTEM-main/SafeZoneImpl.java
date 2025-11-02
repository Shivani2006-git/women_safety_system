/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
public class SafeZoneImpl extends SafeZone {

    public SafeZoneImpl() {
        // You can preload zones here or from a file/database
        safeZones.add("school");
        safeZones.add("home");
        safeZones.add("hospital");
        safeZones.add("library");
        safeZones.add("mall");
    }

    @Override
    public void addSafeZone(String zone) {
        if (!safeZones.contains(zone.toLowerCase())) {
            safeZones.add(zone.toLowerCase());
        }
    }

    @Override
    public void removeSafeZone(String zone) {
        safeZones.remove(zone.toLowerCase());
    }

    public void logPresence(String phoneNumber, String location) {
        try (FileWriter fw = new FileWriter("safezone_log.txt", true)) {
            fw.write("Child Phone: " + phoneNumber +
                    " was in safe zone: " + location +
                    " at " + LocalDateTime.now() + "\n");
        } catch (IOException e) {
            System.out.println("Error logging safe zone visit: " + e.getMessage());
        }
    }

   public void displaySafeZones() {
       System.out.println("the safezone are:");
        getSafeZones();
    }
}