 <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="student.StudentManagement" %>
<%
    StudentManagement stu = (StudentManagement) request.getAttribute("StudentManagement");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit student</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            padding: 30px;
        }
        h2 {
            color: #333;
        }
        form {
            background-color: #fff;
            padding: 20px;
            width: 400px;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        label {
            font-weight: bold;
        }
        input[type="text"],
        input[type="email"] {
            width: 100%;
            padding: 8px;
            margin-top: 6px;
            margin-bottom: 16px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        input[type="submit"] {
            background-color: #007bff;
            color: white;
            padding: 10px 18px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background-color: #0056b3;
        }
        .back-link {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            color: #007bff;
        }
        .back-link:hover {
            text-decoration: underline;
        }
        .error {
            color: red;
            font-weight: bold;
        }
    </style>
</head>
<body>

<%
    if (stu == null) {
%>
    <p class="error">Error: student not found!</p>
    <a href="Studnetservelt" class="back-link">Back to student list</a>
<%
    } else {
%>

<h2>Edit student</h2>
<form action="Studnetservlet" method="post">
    <!-- Hidden field to send ID -->
    <input type="hidden" name="studentid" value="<%= stu.getStudentId() %>"/>
        
        <label for="name">Name</label>
      <input type="text" id="name" name="name" value="<%= stu.getName() %>" required/>
        
         <label for="fathername">fatherName</label>
             <input type="text" id="fathername" name="fathername" value="<%= stu.getFatherName() %>" required/>

        <label for="email">Email</label>
              <input type="text" id="email" name="email" value="<%= stu.getEmail() %>" required/>

        <label for="gender">Gender</label>
             <input type="text" id="gender" name="gender" value="<%= stu.getGender() %>" required/>
        
         <label for="contact">contact</label>
              <input type="text" id="contact" name="contact" value="<%= stu.getContact() %>" required/>

 

    <!-- Trigger servlet update -->
    <input type="hidden" name="action" value="UPDATE"/>
    <input type="submit" value="Update student"/>
</form>

<a href="Studentservlet" class="back-link">Back to student list</a>

<%
    }
%>

</body>
</html>