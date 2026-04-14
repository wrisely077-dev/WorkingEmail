package controller;

import util.DBConnection;
import util.EmailUtil;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try(Connection conn = DBConnection.getConnection()){

            String sql = "SELECT * FROM users WHERE email = ? AND password = ? AND access_status = 'Active'";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                if(rs.getString("is_verified").equals("N")){
                    response.sendRedirect("otp_verification.jsp?email=" + email);
                    return;
                }

                HttpSession session = request.getSession();
                session.setAttribute("user_id", rs.getInt("user_id"));
                session.setAttribute("role_id", rs.getInt("role_id"));
                session.setAttribute("email", email);

                int role = rs.getInt("role_id");

                // Optional: Send login notification email
                String subject = "Login Alert - SCMS";
                String body = "Your account was accessed at " + java.time.LocalDateTime.now() + 
                             "\nIf this wasn't you, please change your password immediately.";
                EmailUtil.sendOTPEmailHTML(email, "Login Alert:\n\nYour account was accessed at " + java.time.LocalDateTime.now());

                if(role == 1)
                    response.sendRedirect("student_dashboard.jsp");
                else if(role == 2)
                    response.sendRedirect("manager_dashboard.jsp");
                else
                    response.sendRedirect("admin_dashboard.jsp");

            } else {
                response.sendRedirect("login.jsp?error=1");
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}