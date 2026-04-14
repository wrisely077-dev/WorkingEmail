<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"/>
<meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Register | TIP-SC</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/scms_styles.css">

<link rel="preconnect" href="https://fonts.googleapis.com"/>
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin/>
<link href="https://fonts.googleapis.com/css2?family=Afacad+Flux:wght@100..1000&display=swap" rel="stylesheet"/>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>   
</head>
<body>

<div class="card">
    <div class="logo">
        <div class="logo-dot"></div>
        <span class="logo-name">TIP-SC</span>
    </div>
    
    <a href="login.jsp">Back to Login</a>
    
    <h1 class="title">REGISTER</h1>
    <p class="sub">Fill in the details exactly as they appear on your enrollment records.</p>
    
    <label class="lbl">ROLE</label>
    <input type="hidden" name="role" id="selectedRole">

    <div class="role-tabs">
    <button type="button" class="rtab" onclick="selectRole(this, 'STUDENT')">
        <i class="fa-solid fa-graduation-cap"></i> <%-- ICON TO BE CHANGED --%>
        STUDENT
    </button>

    <button type="button" class="rtab" onclick="selectRole(this, 'MANAGER')">
        <i class="fa-solid fa-briefcase"></i> <%-- ICON TO BE CHANGED --%>
        MANAGER
    </button>

    <button type="button" class="rtab" onclick="selectRole(this, 'ADMIN')">
        <i class="fa-solid fa-desktop"></i> <%-- ICON TO BE CHANGED --%>
        ADMIN
    </button>
    </div>

    <% String error = request.getParameter("error");
       if(error != null){ %>
        <div class="warn">Registration failed. Please check details.</div>
    <% } %>

    <form action="RegisterServlet" method="post">

    <div class="f">
        <label class="lbl">STUDENT / EMPLOYEE ID</label>
        <div class="iw no-icon">
            <input type="text" name="school_id" required>
        </div>
    </div>

    <div class="f">
        <label class="lbl">FIRST NAME</label>
        <div class="iw no-icon">
            <input type="text" name="first_name" required>
        </div>
    </div>

    <div class="f">
        <label class="lbl">LAST NAME</label>
        <div class="iw no-icon">
            <input type="text" name="last_name" required>
        </div>
    </div>

    <div class="f">
        <label class="lbl">CAMPUS</label>
        <div class="iw no-icon">
            <select name="campus" required>
                <option value="">Select Campus</option>
                <option value="MNL">Manila</option>
                <option value="QC">Quezon City</option>
            </select>
        </div>
    </div>

    <div class="f">
        <label class="lbl">SCHOOL EMAIL</label>
        <div class="iw no-icon">
            <input type="email" name="email" required>
        </div>
    </div>

    <div class="f">
        <label class="lbl">PROGRAM</label>
        <div class="iw no-icon">
            <select name="role" required>
                <option value="">Select Program</option>
                <option value="STUDENT">Student</option>
                <option value="MANAGER">Manager</option>
                <option value="ADMIN">Admin</option>
            </select>
        </div>
    </div>

    <button type="submit" class="btn btn-y">REGISTER</button>
    </form>

</div>

</body>
</html>