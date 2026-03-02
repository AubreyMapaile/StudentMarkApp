<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Result - Student Mark App</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 400px;
            margin: 80px auto;
            background: #fff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            text-align: center;
        }

        .red { color: #e74c3c; font-weight: bold; }
        .green { color: #27ae60; font-weight: bold; }
        .blue { color: #2980b9; font-weight: bold; }

        .btn {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            font-weight: bold;
            cursor: pointer;
            text-decoration: none;
            color: #fff;
            transition: background 0.3s ease;
        }

        .btn-red { background: #e74c3c; }
        .btn-red:hover { background: #c0392b; }

        .btn-green { background: #27ae60; }
        .btn-green:hover { background: #1e8449; }

        .btn-blue { background: #2980b9; }
        .btn-blue:hover { background: #1f6391; }
    </style>
</head>
<body>
<div class="container">
    <h1>Student Mark Submitted</h1>
    <p><strong>Name:</strong> <%= request.getAttribute("studentName") %></p>
    <p><strong>Mark:</strong> <%= request.getAttribute("mark") %></p>
    <p class="<%= request.getAttribute("color") %>">
        <%= request.getAttribute("result") %>
    </p>
    <a href="<%= request.getContextPath() %>/index.jsp"
       class="btn btn-<%= request.getAttribute("color") %>">
        Submit Another
    </a>
</div>
</body>
</html>