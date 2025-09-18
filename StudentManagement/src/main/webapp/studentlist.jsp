<%@ page import="java.util.List" %>
<%@ page import="student.StudentManagement" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student details list</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f2f2f2;
            padding: 20px;
        }
        h2 {
            color: #333;
        }
        a.button {
            background-color: #28a745;
            color: white;
            padding: 8px 14px;
            text-decoration: none;
            border-radius: 4px;
            margin-bottom: 15px;
            display: inline-block;
        }
        a.button:hover {
            background-color: #218838;
        }
        table {
            border-collapse: collapse;
            width: 100%;
            background-color: #fff;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px;
            border: 1px solid #ddd;
        }
        th {
            background-color: #007bff;
            color: white;
        }
        td a {
            color: #007bff;
            text-decoration: none;
        }
        td a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<h2>Student list</h2>
<a class="button" href="http://localhost:8086/StudentManagement/create-student.jsp">Add New student</a>

<br><br>

<table>
    <thead>
        <tr>
            <th>StudentID</th><th>Name</th><th>fathername</th><th>Email</th><th>gender</th><th>contact</th><th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <%
        List<StudentManagement> list = (List<StudentManagement>) request.getAttribute("studentlist");
        if (list != null && !list.isEmpty()) {
            for (StudentManagement s : list) {
    %>
        <tr>
            <td><%= s.getStudentId() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getFatherName() %></td> 
            <td><%= s.getEmail() %></td>
            <td><%= s.getGender() %></td>
            <td><%= s.getContact() %></td>
            <td>
                <a href="Studnetservlet?action=EDIT&studentid=<%= s.getStudentId() %>">Edit</a> |
                <a href="Studnetservlet?action=DELETE&id=<%= s.getStudentId() %>" onclick="return confirm('Are you sure you want to delete this student?')">Delete</a>
            </td>
        </tr>
    <%
            }
        } else {
    %>
        <tr><td colspan="5">No student data found.</td></tr>
    <%
        }
    %>
    </tbody>
</table>

</body>
</html>