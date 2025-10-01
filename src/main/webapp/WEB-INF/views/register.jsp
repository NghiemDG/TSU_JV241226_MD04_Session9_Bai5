<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 10/1/2025
  Time: 9:50 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng Ký</title>
    <link rel="stylesheet" href="/css/register.css">
</head>
<body>
<div class="container">
    <h2>Đăng Ký</h2>
    <form action="/register" method="post">
        <div class="form-group">
            <label for="username">Tên đăng nhập</label>
            <input type="text" id="username" name="username" required>
        </div>

        <div class="form-group">
            <label for="password">Mật khẩu</label>
            <input type="password" id="password" name="password" required>
        </div>

        <div class="form-group">
            <label for="confirmPassword">Xác nhận mật khẩu</label>
            <input type="password" id="confirm-password" name="confirmPassword" required>
        </div>

        <button type="submit">Đăng Ký</button>

        <div class="login-link">
            Đã có tài khoản? <a href="#">Đăng nhập</a>
        </div>
    </form>
</div>
</body>
</html>