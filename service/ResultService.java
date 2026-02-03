package service;

import db.DBConnection;
import java.sql.*;

public class ResultService {

    public void addStudent(String name, String rollNo, int marks) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO students(name, roll_no, marks) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, rollNo);
            ps.setInt(3, marks);
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewResult(String rollNo) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Name  : " + rs.getString("name"));
                System.out.println("Roll  : " + rs.getString("roll_no"));
                System.out.println("Marks : " + rs.getInt("marks"));
            } else {
                System.out.println("Result not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(String rollNo) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);
            ps.executeUpdate();
            System.out.println("Student deleted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
