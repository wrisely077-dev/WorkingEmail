<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Change Password</title>
</head>
<body>

<h2>Change Password</h2>

<form action="ChangePasswordServlet" method="post">
    <input type="hidden" name="email" value="<%= request.getParameter("email") %>">

    New Password: <input type="password" name="new_password" required><br><br>
    Confirm Password: <input type="password" name="confirm_password" required><br><br>

    <button type="submit">Change Password</button>
</form>

</body>
</html>