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
<title>Upadte the status</title>
</head>
<body>
<%
	int cmpId = Integer.parseInt(request.getParameter("id"));
    UserDao uad=new UserDao();
    Complaint cp=uad.getComplaint(cmpId);
%>

<h1>Update Complaint status</h1>
<form action="updateStatus" method="post">
    Id : <input type="hidden" name="id" value="<%= cmpId %>"><br><br>
    status : <input type="text" name="name" value="<%= cp.getStatus() %>"><br><br>
	<input type="submit" value="UpdateStatus">
</form>
</body>
</html>