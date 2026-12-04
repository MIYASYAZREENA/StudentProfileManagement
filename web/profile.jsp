
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.studentprofile.model.ProfileBean" %>

<%
    ProfileBean profile =
        (ProfileBean) request.getAttribute("profile");

    if (profile == null) {
        response.sendRedirect("index.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Profile</title>
</head>

<body>

    <h1>Student Profile Submitted Successfully!</h1>

    <h2>Student Information</h2>

    <table border="1" cellpadding="10">

        <tr>
            <th>Student ID</th>
            <td><%= profile.getStudentID() %></td>
        </tr>

        <tr>
            <th>Name</th>
            <td><%= profile.getName() %></td>
        </tr>

        <tr>
            <th>Programme</th>
            <td><%= profile.getProgramme() %></td>
        </tr>

        <tr>
            <th>Email</th>
            <td><%= profile.getEmail() %></td>
        </tr>

        <tr>
            <th>Hobbies</th>
            <td><%= profile.getHobbies() %></td>
        </tr>

        <tr>
            <th>Introduction</th>
            <td><%= profile.getIntroduction() %></td>
        </tr>

    </table>

    <br>

    <a href="index.html">Back to Registration</a>

</body>
</html>
