<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>OTP Verification</title>
</head>
<body>

<h2>Enter OTP</h2>

<form action="VerifyOTPServlet" method="post">
    <input type="hidden" name="email" value="<%= request.getParameter("email") %>">
    OTP: <input type="text" name="otp" required>
    <button type="submit">Verify</button>
</form>

</body>
</html>