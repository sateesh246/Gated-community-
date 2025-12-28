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

@WebServlet("/updateServlet")
public class UpdateServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("userName");
		int noOfDays = Integer.parseInt(request.getParameter("noOfDays"));
		String complaint = request.getParameter("complaint");
		String flatNo = request.getParameter("flatNo");
		int id = Integer.parseInt(request.getParameter("id"));
		Complaint complaintt=new Complaint(id,userName, noOfDays, complaint, flatNo);
		UserDao uad=new UserDao();
		uad.updateComplaintDetails(complaintt);
	//	RequestDispatcher requestDispatcher = request.getRequestDispatcher("UpdateDelete.jsp");
	//	requestDispatcher.forward(request, response);
		response.sendRedirect("UpdateDelete");

	}

}
