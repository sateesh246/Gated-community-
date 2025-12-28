package com.gated.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.gated.dao.UserDao;
import com.gated.model.Complaint;

@WebServlet("/UpdateCancelComplaint")
public class UpdateCancelComplaint extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String userName = (String)session.getAttribute("userName");
		UserDao uad=new UserDao();
		String st="raised";
		List<Complaint> allComplaintsBySpecificUser = uad.getAllComplaintsBySpecificUserAndRaised(userName,st);
		request.setAttribute("complaintsByUser", allComplaintsBySpecificUser);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("UpdateDelete.jsp");
		requestDispatcher.forward(request, response);   
		
	}

}
