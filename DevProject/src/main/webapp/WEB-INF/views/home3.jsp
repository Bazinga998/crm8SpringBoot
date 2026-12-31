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
	<h1>서버로 받은 ArrayList<String> </h1>
	<c:forEach var="name" items="${ls}">
	<c:out value="${name}" /> <br>
	 </c:forEach>
</body>
</html>