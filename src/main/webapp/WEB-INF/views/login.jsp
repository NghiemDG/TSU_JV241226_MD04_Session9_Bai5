<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 10/1/2025
  Time: 9:48 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng Nhập</title>
    <link rel="stylesheet" href="/css/login.css">
</head>
<body>
<div class="container">
    <h2>Đăng Nhập</h2>
    <form action="/login" method="post">
        <div class="form-group">
            <label for="username">Tên đăng nhập</label>
            <input type="text" id="username" name="username" required>
        </div>

        <div class="form-group">
            <label for="password">Mật khẩu</label>
            <input type="password" id="password" name="password" required>
        </div>

        <div class="forgot-password">
            <a href="#">Quên mật khẩu?</a>
        </div>

        <button type="submit">Đăng Nhập</button>

        <div class="register-link">
            Chưa có tài khoản? <a href="#">Đăng ký ngay</a>
        </div>
    </form>
</div>
</body>
</html>