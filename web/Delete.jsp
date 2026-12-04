
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Delete Student Profile</title>
</head>
<body>

    <h1>Delete Student Profile</h1>

    <form action="DeleteServlet" method="post">

        <label>Student ID:</label><br>
        <input type="text" name="studentID" required>
        <br><br>

        <button type="submit"
                onclick="return confirm('Are you sure you want to delete this profile?');">
            Delete Profile
        </button>

        <button type="reset">Reset</button>

    </form>

    <br>
    <a href="index.html">Back to Registration</a>

</body>
</html>
