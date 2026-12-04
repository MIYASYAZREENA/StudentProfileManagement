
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

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            String sql = "SELECT * FROM APP.PROFILE";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Student Profile List</title>");

                out.println("<style>");
                out.println("body {");
                out.println("font-family: Arial, sans-serif;");
                out.println("background-color: #f0f3f9;");
                out.println("margin: 0;");
                out.println("padding: 40px;");
                out.println("}");

                out.println(".container {");
                out.println("background: white;");
                out.println("padding: 30px;");
                out.println("border-radius: 12px;");
                out.println("max-width: 1200px;");
                out.println("margin: auto;");
                out.println("box-shadow: 0 4px 15px rgba(0,0,0,0.08);");
                out.println("}");

                out.println("h1 {");
                out.println("color: #17365d;");
                out.println("text-align: center;");
                out.println("margin-bottom: 30px;");
                out.println("}");

                out.println("table {");
                out.println("width: 100%;");
                out.println("border-collapse: collapse;");
                out.println("margin-top: 20px;");
                out.println("}");

                out.println("th {");
                out.println("background-color: #17365d;");
                out.println("color: white;");
                out.println("padding: 14px;");
                out.println("}");

                out.println("td {");
                out.println("padding: 12px;");
                out.println("border: 1px solid #e2e8f0;");
                out.println("text-align: center;");
                out.println("}");

                out.println("tr:nth-child(even) {");
                out.println("background-color: #f1f5f9;");
                out.println("}");

                out.println("tr:hover {");
                out.println("background-color: #e2eaf5;");
                out.println("}");

                out.println(".back-link {");
                out.println("display: inline-block;");
                out.println("margin-top: 25px;");
                out.println("color: #17365d;");
                out.println("text-decoration: none;");
                out.println("font-weight: bold;");
                out.println("}");

                out.println(".back-link:hover {");
                out.println("text-decoration: underline;");
                out.println("}");

                out.println("</style>");
                out.println("</head>");

                out.println("<body>");
                out.println("<div class='container'>");

                out.println("<h1>Student Profile List</h1>");

                out.println("<table>");

                out.println("<tr>");
                out.println("<th>Student ID</th>");
                out.println("<th>Full Name</th>");
                out.println("<th>Programme</th>");
                out.println("<th>Email</th>");
                out.println("<th>Hobbies</th>");
                out.println("<th>Introduction</th>");
                out.println("</tr>");

                while (rs.next()) {

                    out.println("<tr>");

                    out.println("<td>" + rs.getString("STUDENTID") + "</td>");
                    out.println("<td>" + rs.getString("NAME") + "</td>");
                    out.println("<td>" + rs.getString("PROGRAMME") + "</td>");
                    out.println("<td>" + rs.getString("EMAIL") + "</td>");
                    out.println("<td>" + rs.getString("HOBBIES") + "</td>");
                    out.println("<td>" + rs.getString("INTRODUCTION") + "</td>");

                    out.println("</tr>");
                }

                out.println("</table>");

                out.println("<a class='back-link' href='index.html'>");
                out.println("&#8592; Back to Registration");
                out.println("</a>");

                out.println("</div>");
                out.println("</body>");
                out.println("</html>");

            } catch (SQLException e) {
                throw new ServletException(
                    "Database retrieval failed.", e);
            }
        }
    }
}

