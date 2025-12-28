<%@ page import="java.util.*, com.gated.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<marquee>Welcome <%= session.getAttribute("userName") %></marquee><hr>
<hr>
<h1>Closed complaints by the user </h1>
<table border="1">

<tr> 
	<th>UserName</th>
	<th>Noofdays</th>
	<th>complaint</th>
	<th>flatno</th>
	<th>status</th>
	<th>id</th>
</tr>
<% List<Complaint> cmpList =(List<Complaint>)request.getAttribute("cmpListt"); 
	for(Complaint cmp : cmpList){
%>
	<tr>
		<td> <%= cmp.getUserName() %> </td>
		<td> <%= cmp.getNoOfDays() %> </td>
		<td> <%= cmp.getComplaint() %> </td>
		<td> <%= cmp.getFlatNo() %> </td>
		<td> <%= cmp.getStatus() %></td>
		<td> <%= cmp.getId() %></td>
	</tr>

<% } %>
</table>


</body>
</html>