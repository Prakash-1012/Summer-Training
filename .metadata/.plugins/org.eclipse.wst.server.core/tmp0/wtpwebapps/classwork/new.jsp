<%@page import="om.jva.db.DbConnect"%>
<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%

String user=request.getParameter("name");
String pass=request.getParameter("pwd");

out.println(user);
out.println(pass);
try
{
Connection connection=DbConnect.getConnection();
out.println(connection);
Statement statement=connection.createStatement();
ResultSet set=statement.executeQuery("select * from user");
String x=user;
int flag=99;
while(set.next())
{
	if(user.equals(set.getString(2)))
	{
				
		flag=100;
		break;
	}
	
}

out.println(x);
if(flag==100)
{
	response.sendRedirect("welcome.jsp");
}
else
{
	response.sendRedirect("index.html");
}






	
	
	
}
catch(Exception e)
{
	out.println(e);
}


















%>


</body>
</html>