

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Student Profile</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

    <h1>Update Student Profile</h1>

    <form action="UpdateServlet" method="GET">

        <label>Enter Student ID:</label><br>
        <input type="text" name="studentID" required>
        <br><br>

        <button type="submit">Search Student</button>
        <button type="reset">Reset</button>

    </form>

    <br>
    <a href="index.html">Back to Registration</a>

</body>
</html>
