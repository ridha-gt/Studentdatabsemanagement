<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
  <title>STUDENT DATABASE MANAGEMENT</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f0f4f8;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 500px;
            background: #fff;
            padding: 30px;
            margin: 80px auto;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
        }

        h2 {
            margin-bottom: 25px;
            color: #333;
            text-align: center;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #444;
        }

        input[type="text"],
        input[type="email"] {
            width: 100%;
            padding: 10px 12px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 16px;
        }

        button {
            background-color: #007bff;
            color: white;
            padding: 12px 18px;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
            width: 100%;
        }

        button:hover {
            background-color: #0056b3;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #007bff;
            text-decoration: none;
        }

        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Register student details</h2>
    <form action="Studnetservlet?action=INSERT" method="post">
    
     <label for="Studentid">Studentid</label> 
        <input type="text" name="Studentid" id="Studentid" required />
        
        <label for="name">Name</label>
        <input type="text" name="name" id="name" required />
        
         <label for="fathername">fatherName</label>
        <input type="text" name="fathername" required />

        <label for="email">email</label>
        <input type="email" name="email" required />

        <label for="gender">gender</label>
        <input type="text" name="gender" required />
        
         <label for="contact">contact</label>
        <input type="text" name="contact" required />

        <button type="submit">Register</button>
    </form>
    <a class="back-link" href="Studnetservlet">← Back to Student registeration</a>
</div>

</body>
</html>