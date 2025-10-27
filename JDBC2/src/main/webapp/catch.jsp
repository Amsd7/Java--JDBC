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
<c:catch var="catchException">
<% int x=5/0; %>
</c:catch>
<c:if test="${catchException!=null}">
<p>the exception is:${catchException}<br/>
there is an exception:${catchException.message}
</p>
</c:if>
</body>
</html>