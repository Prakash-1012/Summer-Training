<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Summer Training </title>
</head>
<body>
<%
String user=request.getParameter("un");
String pass=request.getParameter("pwd");










if(user.equals("admin") && pass.equals("1234")){
	response.sendRedirect("welcome.jsp");
	
}
else{
	response.sendRedirect("index.html");
}

%>




</body>
</html>