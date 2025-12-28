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

@WebServlet("/closedComplaint")
public class ClosedComplaint extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String userName = (String)session.getAttribute("userName");
		String stt="closed";
		UserDao uad=new UserDao();
		List<Complaint> allComplaintsBySpecificUserAndClosed = uad.getAllComplaintsBySpecificUserAndClosed(userName,stt);
		request.setAttribute("cmpListt", allComplaintsBySpecificUserAndClosed);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("ClosedComplaints.jsp");
		requestDispatcher.forward(request, response);
	}

}
