<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>tag example</title>
</head>
<body>
    <c:set var="salary" scope="session" value="${20000 * 2}" />
    <c:out value="${salary}"/>
</body>
</html>