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
    <a href="/seeds/add" class="btn btn-success">Thêm Hạt Giống</a>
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
        <c:forEach items="${seeds}" var="s">
            <tr>
                <td>${s.id}</td>
                <td>${s.seedName}</td>
                <td>${s.quantity}</td>
                <td>${s.category.cateName}</td>
                <td>
                    <a href="/seeds/edit/${s.id}" class="btn-edit">Sửa</a>
                    <a class="btn-delete">Xóa</a>
                </td>
            </tr>
        </c:forEach>

        </tbody>
    </table>

    <div class="pagination">
        <c:forEach begin="1" end="${totalPages}" varStatus="loop">
            <a href="/seeds?page=${loop.index}&limit=5&currentPage=${loop.index}" class="${currentPage == loop.index ? 'active' : ''}">${loop.index}</a>
        </c:forEach>

    </div>
</div>
</body>
</html>