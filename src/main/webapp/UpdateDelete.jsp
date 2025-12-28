<%@ page import="java.util.*, com.gated.model.*" language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<marquee>Welcome <%= session.getAttribute("userName") %></marquee><hr>
<hr>
<table border="1">

<tr> 
	<th>UserName</th>
	<th>Noofdays</th>
	<th>complaint</th>
	<th>flatno</th>
	<th>status</th>
	<th>id</th>
	<th>update</th>
	 <th>delete<th>
</tr>
<% List<Complaint> cmpList =(List<Complaint>)request.getAttribute("complaintsByUser"); 
	for(Complaint cmp : cmpList){
%>
	<tr>
		<td> <%= cmp.getUserName() %> </td>
		<td> <%= cmp.getNoOfDays() %> </td>
		<td> <%= cmp.getComplaint() %> </td>
		<td> <%= cmp.getFlatNo() %> </td>
		<td> <%= cmp.getStatus() %></td>
		<td> <%= cmp.getId() %></td>
		<td> <a href="updateComplaint.jsp?id=<%= cmp.getId() %>">Update Complaint</a> </td>
		<td> <a href="delete?id=<%= cmp.getId() %> ">Delete complaint</a> </td>
	</tr>

<% } %>
</table>

</body>
</html>