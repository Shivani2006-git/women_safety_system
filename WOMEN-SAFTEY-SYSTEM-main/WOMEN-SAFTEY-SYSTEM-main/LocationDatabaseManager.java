/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */

import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LocationDatabaseManager {
    public Connection conn;
      
    public  void storeLocation(String phoneNumber, String location) {
        String url = "jdbc:mysql://localhost:3306/student_db";
         String user ="root" ;
         String password = "abc@0987" ;
        try (Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO location_logs (phoneNumber, location) VALUES (?, ?)")){
            pstmt.setString(1, phoneNumber);
            pstmt.setString(2, location);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
public String retrieveLocations(String phoneNumber) {
    String url = "jdbc:mysql://localhost:3306/student_db";
    String user = "root";
    String password = "abc@0987";
    String result = "";

    String selectQuery = "SELECT id, location, timestamp FROM location_logs WHERE phoneNumber = ? ORDER BY timestamp DESC LIMIT 1";
    String deleteQuery = "DELETE FROM location_logs WHERE phoneNumber = ? AND id != ?";

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement selectStmt = conn.prepareStatement(selectQuery)) {

        // Step 1: Get the latest location
        selectStmt.setString(1, phoneNumber);
        ResultSet rs = selectStmt.executeQuery();

        if (rs.next()) {
            int latestId = rs.getInt("id");
            result = rs.getString("timestamp") + " - " + rs.getString("location");

            // Step 2: Delete all older locations (i.e., not the latest one)
            try (PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery)) {
                deleteStmt.setString(1, phoneNumber);
                deleteStmt.setInt(2, latestId);
                deleteStmt.executeUpdate();
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return result;
}


public void storeAlert(String phoneNumber, String alertMessage) {
    String url = "jdbc:mysql://localhost:3306/student_db";
    String user = "root";
    String password = "abc@0987";

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement pstmt = conn.prepareStatement("INSERT INTO alerts (phoneNumber, alertMessage) VALUES (?, ?)")) {
        pstmt.setString(1, phoneNumber);
        pstmt.setString(2, alertMessage);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    public String retrieveAlerts(String phone) {
    String url = "jdbc:mysql://localhost:3306/student_db";
    String user = "root";
    String password = "abc@0987";
    String result = "";

    String selectQuery = "SELECT alertMessage, timestamp FROM alerts WHERE phoneNumber = ?";
    

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement selectStmt = conn.prepareStatement(selectQuery);
         ) {

        // Step 1: Retrieve the latest alert
        selectStmt.setString(1, phone);
        ResultSet rs = selectStmt.executeQuery();

        if (rs.next()) {
            result = rs.getString("timestamp") + " - " + rs.getString("alertMessage");

            
            
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return result;
}


}
    



