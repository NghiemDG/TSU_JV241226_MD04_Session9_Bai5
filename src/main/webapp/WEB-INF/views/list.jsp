<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/29/2025
  Time: 2:46 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách Hạt Giống</title>
    <link rel="stylesheet" href="/css/list-style.css">
</head>
<body>
<div class="container">
    <h1>Danh sách Hạt Giống</h1>

    <input type="text" class="search-box" placeholder="Tìm kiếm theo tên hạt giống">

    <button class="btn btn-primary">Tìm Kiếm</button>
    <button class="btn btn-success">Thêm Hạt Giống</button>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Tên Hạt Giống</th>
            <th>Số Lượng</th>
            <th>Danh Mục</th>
            <th>Hành Động</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${categories}" var="c">
            <tr>
                <td>${c.id}</td>
                <td>${c.cateName}</td>
                <td>100</td>
                <td>${c.description}</td>
                <td>
                    <button class="btn-edit">Sửa</button>
                    <button class="btn-delete">Xóa</button>
                </td>
            </tr>
        </c:forEach>

        </tbody>
    </table>

    <div class="pagination">
        <a href="#" class="active">1</a>
        <a href="#">2</a>
    </div>
</div>
</body>
</html>