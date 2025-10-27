<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <%@ page isELIgnored="false" %>
       
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<c:set var="salary" scope="session" value="${2000*2}"/>
<c:out value="${salary}"/>
<c:choose>
<c:when test="${salary<=0}">
salary is very low to survive.
</c:when>
<c:when test="${salary>1000 }">
salary is very good.
</c:when>
<c:otherwise>
no comment
</c:otherwise>
</c:choose>
</body>
</html>