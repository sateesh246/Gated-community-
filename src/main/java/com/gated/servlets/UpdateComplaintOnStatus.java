package com.gated.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.gated.dao.AdminDao;
import com.gated.model.Complaint;
@WebServlet("/updateStatus")
public class UpdateComplaintOnStatus extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String st = request.getParameter("status");
		Complaint cd=new Complaint(id,st);
		AdminDao ado=new AdminDao();
		ado.updateStatus(cd);
		response.sendRedirect("AllComplaints.jsp");
		
	}

}
