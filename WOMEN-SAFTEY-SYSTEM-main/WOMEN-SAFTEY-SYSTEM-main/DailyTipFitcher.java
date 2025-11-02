/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Amjad Enterprises
 */
public class DailyTipFitcher {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "abc@0987";

    public String getDailyTip() {
        String tip = "Stay positive and keep going!";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            Statement stmt = con.createStatement();
            String query = "SELECT tip FROM INSERT INTO women_safety_advice (tip) VALUES ORDER BY RAND() LIMIT 1";
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                tip = rs.getString("tip");
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Error fetching tip: " + e.getMessage());
        }
        return tip;
    }

    public List<String> getAllTips() {
        List<String> tips = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            Statement stmt = con.createStatement();
            String query = "SELECT tip FROM  women_safety_advice";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                tips.add(rs.getString("tip"));
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Error fetching all tips: " + e.getMessage());
        }
        return tips;
    }
}