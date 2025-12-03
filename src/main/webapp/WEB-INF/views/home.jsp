<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<h1>Book Management</h1>
<body>
<form action="/books" method="get">
    <input type="text" name="search" value="${search}" placeholder="input movie name">
    <input type="submit" value="search">
</form>
<a href="/movie/add" class="btn">Add New Book</a>
<table>
    <thead>
    <tr>
        <th>Title</th>
        <th>Director</th>
        <th>ReleaseDate</th>
        <th>Rating</th>
        <th>Action</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="movie" items="${movies}">
        <tr>
            <td>${movie.title}</td>
            <td>${movie.director}</td>
            <td>${movie.releaseDate}</td>
            <td>${movie.rating}</td>
            <td>
                <a href="/movies/delete/${movie.id}">Delete</a>
                <a href="/movies/edit/${movie.id}">Edit</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<div>
    <c:forEach var="i" items="${totalPage}">
        <a href="/movies?page=${i}">${i+1}</a>
    </c:forEach>
</div>

</body>
</html>