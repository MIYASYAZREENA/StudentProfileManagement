
package com.studentprofile.controller;

import com.studentprofile.util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {

    // Search and retrieve student information
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String studentID = request.getParameter("studentID");

        String sql = "SELECT * FROM APP.PROFILE WHERE STUDENTID=?";

        try (PrintWriter out = response.getWriter();
             Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentID);

            try (ResultSet rs = ps.executeQuery()) {

                out.println("<html><head>");
                out.println("<title>Edit Student Profile</title>");
                out.println("<link rel='stylesheet' href='style.css'>");
                out.println("</head><body>");

                if (rs.next()) {

                    out.println("<h1>Edit Student Profile</h1>");

                    out.println("<form action='UpdateServlet' method='POST'>");

                    out.println("Student ID:<br>");
                    out.println("<input type='text' name='studentID' value='"
                            + escape(rs.getString("STUDENTID"))
                            + "' readonly><br><br>");

                    out.println("Full Name:<br>");
                    out.println("<input type='text' name='name' value='"
                            + escape(rs.getString("NAME"))
                            + "' required><br><br>");

                    out.println("Programme:<br>");
                    out.println("<input type='text' name='programme' value='"
                            + escape(rs.getString("PROGRAMME"))
                            + "' required><br><br>");

                    out.println("Email:<br>");
                    out.println("<input type='email' name='email' value='"
                            + escape(rs.getString("EMAIL"))
                            + "' required><br><br>");

                    out.println("Hobbies:<br>");
                    out.println("<input type='text' name='hobbies' value='"
                            + escape(rs.getString("HOBBIES"))
                            + "' required><br><br>");

                    out.println("Introduction:<br>");
                    out.println("<textarea name='introduction' rows='5' cols='40' required>"
                            + escape(rs.getString("INTRODUCTION"))
                            + "</textarea><br><br>");

                    out.println("<button type='submit'>Update Profile</button>");
                    out.println("<button type='reset'>Reset</button>");

                    out.println("</form>");

                } else {

                    out.println("<h2>Student ID not found!</h2>");
                    out.println("<a href='Update.jsp'>Try Again</a>");
                }

                out.println("<br><br>");
                out.println("<a href='index.html'>Back to Registration</a>");
                out.println("</body></html>");
            }

        } catch (SQLException e) {
            throw new ServletException("Database retrieval failed.", e);
        }
    }

    // Update student information
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        String sql = "UPDATE APP.PROFILE SET NAME=?, "
                + "PROGRAMME=?, EMAIL=?, HOBBIES=?, "
                + "INTRODUCTION=? WHERE STUDENTID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, programme);
            ps.setString(3, email);
            ps.setString(4, hobbies);
            ps.setString(5, introduction);
            ps.setString(6, studentID);

            int result = ps.executeUpdate();

            try (PrintWriter out = response.getWriter()) {

                out.println("<html><head>");
                out.println("<title>Update Result</title>");
                out.println("<link rel='stylesheet' href='style.css'>");
                out.println("</head><body>");

                if (result > 0) {
                    out.println("<h2>Student Profile Updated Successfully!</h2>");
                } else {
                    out.println("<h2>Student ID not found!</h2>");
                }

                out.println("<br><a href='Update.jsp'>Back to Update</a>");
                out.println("<br><br><a href='ViewServlet'>View Student Profiles</a>");
                out.println("<br><br><a href='index.html'>Back to Registration</a>");

                out.println("</body></html>");
            }

        } catch (SQLException e) {
            throw new ServletException("Database update failed.", e);
        }
    }

    // Escape HTML characters
    private String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
