package controller;

import util.DBConnection;
import util.EmailUtil;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String schoolId = request.getParameter("school_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String role = request.getParameter("role");

        System.out.println("=== REGISTRATION ATTEMPT ===");
        System.out.println("School ID: " + schoolId);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Role: " + role);

        String otp = String.valueOf((int)(Math.random()*900000)+100000);
        System.out.println("Generated OTP: " + otp);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            System.out.println("✓ Database connection successful");

            String sql = "INSERT INTO users (school_id, first_name, last_name, email, password, role_id, otp_code, otp_expiry) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, SYSTIMESTAMP + INTERVAL '10' MINUTE)";

            System.out.println("SQL: " + sql);
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, schoolId);
            ps.setString(2, firstName);
            ps.setString(3, lastName);
            ps.setString(4, email);
            ps.setString(5, "TEMP123");
            ps.setInt(6, role.equals("STUDENT")?1:role.equals("MANAGER")?2:3);
            ps.setString(7, otp);

            int rowsInserted = ps.executeUpdate();
            System.out.println("✓ Rows inserted: " + rowsInserted);

            // Send OTP via Email
            System.out.println("Attempting to send OTP email...");
            boolean emailSent = EmailUtil.sendOTPEmailHTML(email, otp);
            
            if(emailSent) {
                System.out.println("✓ OTP email sent successfully to: " + email);
            } else {
                System.out.println("⚠ Warning: Failed to send OTP email to: " + email);
            }

            System.out.println("✓ Registration successful, redirecting...");
            response.sendRedirect("otp_verification.jsp?email=" + email);

        } catch(SQLException e) {
            System.err.println("❌ DATABASE ERROR: " + e.getMessage());
            System.err.println("Error Code: " + e.getErrorCode());
            System.err.println("SQL State: " + e.getSQLState());
            e.printStackTrace();
            response.sendRedirect("register.jsp?error=Database error: " + e.getMessage());
        } catch(Exception e) {
            System.err.println("❌ GENERAL ERROR: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("register.jsp?error=" + e.getMessage());
        } finally {
            try {
                if(conn != null) conn.close();
            } catch(SQLException e) {
                e.printStackTrace();
            }
        }
    }
}