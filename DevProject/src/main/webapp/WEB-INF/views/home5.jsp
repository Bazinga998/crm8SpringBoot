<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>서버로 받은 Member 객체</h1>
	<table border="1">
	<c:forEach var="hobby"   items="${Member.hobbyList}">
		<tr>
			<td>${hobby}</td>
		</tr>
	</c:forEach>
	</table>
</body>
</html>