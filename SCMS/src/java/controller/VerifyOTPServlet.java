package controller;

import util.DBConnection;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/VerifyOTPServlet")
public class VerifyOTPServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String otp = request.getParameter("otp");

        try(Connection conn = DBConnection.getConnection()){

            String sql = "SELECT * FROM users WHERE email=? AND otp_code=? AND otp_expiry > SYSTIMESTAMP";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, otp);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                response.sendRedirect("force_change_password.jsp?email=" + email);
            } else {
                response.sendRedirect("otp_verification.jsp?email=" + email + "&error=1");
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}