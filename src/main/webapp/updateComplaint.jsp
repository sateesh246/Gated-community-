<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.Connection"%>
<%@page import="com.gated.model.Complaint" %>
<%@page import="com.gated.dao.UserDao" %>
<%@ page language="java"  import="com.gated.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
	int cusId = Integer.parseInt(request.getParameter("id"));
    UserDao uad= new UserDao();
    Complaint cmp=uad.getComplaint(cusId);
    
%>
<form action="updateServlet" method="post">
User Name:<input type="text" name="userName" value="<%= cmp.getUserName() %>"><br><br>
Number of Days:<input type="number" id="noOfDays" name="noOfDays" required><br><br>
Complaint:<textarea id="complaint" name="complaint" rows="4" cols="50" required></textarea><br><br>
Flat No.:<input type="text" id="flatNo" name="flatNo" required><br><br>
id:<input type="text" id="id" name="id" required><br><br>
<input type="submit" value="Submit">
</form>
</body>
</html>