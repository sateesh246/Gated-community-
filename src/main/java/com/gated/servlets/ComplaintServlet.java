package com.gated.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.gated.dao.UserDao;
import com.gated.model.Complaint;

@WebServlet("/Complaint")
public class ComplaintServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("userName");
		int noOfDays = Integer.parseInt(request.getParameter("noOfDays"));
		String complaint = request.getParameter("complaint");
		String flatNo = request.getParameter("flatNo");
		Complaint complaintt=new Complaint(userName, noOfDays, complaint, flatNo);
		UserDao uad=new UserDao();
		uad.saveCompliant(complaintt);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("user");
		requestDispatcher.forward(request, response);
	}

}
