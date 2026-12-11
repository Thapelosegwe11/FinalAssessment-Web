package Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {

    //RegisteredUser credentials variables.
    public static String firstnameFromDB;
    public static String lastnameFromDB;
    public static String emailFromDB;
    public static String passwordFromDB;

    //AdminUser Credentials variables.
    public static String adminEmailFromDB;
    public static String adminPasswordFromDB;


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(Routes.DB_URL, Routes.DB_USERNAME, Routes.DB_PASSWORD);


    }

    public static void insertUserDetails(String firstname, String lastname, String email, String password) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "INSERT INTO TheOffice (firstname, lastname, email, password) VALUES (?, ?, ?, ?)")) {
            ps.setString(1, firstname);
            ps.setString(2, lastname);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.executeUpdate();

        } catch (SQLException e){
            System.out.println("Error inserting values" + e.getMessage());
        }
    }

    public static void getUserDetails(String userEmail) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement("SELECT * FROM TheOffice WHERE email = ?")) {
            ps.setString(1, userEmail);
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    firstnameFromDB = resultSet.getString("firstname");
                    lastnameFromDB = resultSet.getString("lastname");
                    emailFromDB = resultSet.getString("email");
                    passwordFromDB = resultSet.getString("password");
                }
            }catch (SQLException e){
                System.out.println("Error executing query" + e.getMessage());
            }
        }
    }

    public static void getAdminDetails() {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement("SELECT * FROM thaps_users WHERE id = 1")) {
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    adminEmailFromDB = resultSet.getString("email");
                    adminPasswordFromDB = resultSet.getString("password");
                    //System.out.println("Admin email from DB: " + adminEmailFromDB);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error executing query: " + e.getMessage());
        }
    }
}