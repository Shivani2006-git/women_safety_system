/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.sql.SQLException;
public class DATABASE {
    public static void insertMessageIntoDatabase(String phoneNumber, String message) {
    String url = "jdbc:mysql://localhost:3306/student_db";
    String user ="root" ;
    String password = "abc@0987" ;

    String sql = "INSERT INTO messages (phoneNumber, message,viewcount) VALUES (?, ?,0)";

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, phoneNumber);
        stmt.setString(2, message);
        stmt.executeUpdate();

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error saving message: " + ex.getMessage());
    }
}
    public static List<String> getMessagesByPhone(String phoneNumber) {
    String url = "jdbc:mysql://localhost:3306/student_db";
    String user = "root";
    String password = "abc@0987";

    List<String> messages = new ArrayList<>();

    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        String selectQuery = "SELECT id, message, viewCount FROM messages WHERE phoneNumber = ?";
        PreparedStatement selectStmt = conn.prepareStatement(selectQuery);
        selectStmt.setString(1, phoneNumber);
        ResultSet rs = selectStmt.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            String msg = rs.getString("message");
            int views = rs.getInt("viewCount");

            messages.add(msg); // Show message to user

            // Delete immediately after first view
            String deleteQuery = "DELETE FROM messages WHERE id = ?";
            PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery);
            deleteStmt.setInt(1, id);
            deleteStmt.executeUpdate(); 
            deleteStmt.close();
        }

        rs.close();
        selectStmt.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return messages;
}
}
    

