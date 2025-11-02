/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */
import java.util.ArrayList;
public abstract class SafeZone {
    protected ArrayList<String> safeZones = new ArrayList<>();

    public abstract void addSafeZone(String zone);
    public abstract void removeSafeZone(String zone);

    public boolean isInSafeZone(String location) {
        return safeZones.contains(location.toLowerCase());
    }

    public ArrayList<String> getSafeZones() {
        return safeZones;
    }
}
