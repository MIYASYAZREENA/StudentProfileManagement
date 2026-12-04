
package com.studentprofile.controller;

import com.studentprofile.util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String studentID = request.getParameter("studentID");

        String sql = "DELETE FROM APP.PROFILE WHERE STUDENTID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentID);

            int result = ps.executeUpdate();

            PrintWriter out = response.getWriter();

            if (result > 0) {
                out.println("<h2>Student Profile Deleted Successfully!</h2>");
            } else {
                out.println("<h2>Student ID not found!</h2>");
            }

            out.println("<a href='Delete.jsp'>Back to Delete</a>");
            out.println("<br><a href='index.html'>Back to Registration</a>");

        } catch (SQLException e) {
            throw new ServletException("Database delete failed.", e);
        }
    }
}
