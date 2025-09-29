<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/30/2025
  Time: 7:27 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm Mới Hạt Giống</title>
    <link rel="stylesheet" href="/css/add-style.css">
</head>
<body>
<div class="container">
    <h1>Cập nhật Hạt Giống</h1>
    <p style="color: red">${error}</p>
    <form method="post" action="/seeds/edit/${seed.id}">
        <div class="form-group">
            <label for="seedName">Tên Hạt Giống</label>
            <input type="text" id="seedName" name="seedName" value="${seed.seedName}">
        </div>

        <div class="form-group">
            <label for="quantity">Số Lượng</label>
            <input type="number" id="quantity" name="quantity" value="${seed.quantity != 0 ? seed.quantity : 0}">
        </div>
        <div class="form-group">
            <label for="category">Danh Mục</label>
            <select id="category" name="category.id">
                <option value="${seed.category.id}">${seed.category.cateName}</option>
                <c:forEach items="${categories}" var="c">
                    <option value="${c.id}">${c.cateName}</option>
                </c:forEach>

            </select>
        </div>
        <input type="hidden" name="id" value="${seed.id}">
        <button type="submit" class="btn-submit">Cập nhật</button>
    </form>
</div>
</body>
</html>