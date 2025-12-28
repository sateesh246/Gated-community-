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

@WebServlet("/UserViewComplaint")
public class UserViewComplaint extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String userName = (String)session.getAttribute("userName");
		String stt="raised";
		UserDao uad=new UserDao();
		List<Complaint> allComplaintsBySpecificUser = uad.getAllComplaintsBySpecificUserAndRaised(userName, stt);
		request.setAttribute("complaintsByUser", allComplaintsBySpecificUser);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("getAllComplaints.jsp");
		requestDispatcher.forward(request, response);
	}
}
