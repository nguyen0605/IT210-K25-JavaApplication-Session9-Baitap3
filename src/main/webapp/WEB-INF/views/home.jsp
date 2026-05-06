<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Bài 3 - Chế độ Ban đêm</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        body.light {
            background: #ffffff;
            color: #1f2937;
        }

        body.dark {
            background: #111827;
            color: #f9fafb;
        }

        button {
            margin-right: 8px;
            padding: 8px 12px;
        }
    </style>
</head>
<body class="${theme}">
<h1>RikkeiMall</h1>
<p>Chế độ hiện tại: <strong>${theme}</strong></p>

<form action="<%= request.getContextPath() %>/change-theme" method="post">
    <button type="submit" name="theme" value="light">Chế độ Sáng</button>
    <button type="submit" name="theme" value="dark">Chế độ Tối</button>
</form>
</body>
</html>
