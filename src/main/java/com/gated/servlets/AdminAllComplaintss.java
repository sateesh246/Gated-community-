package com.gated.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.gated.dao.AdminDao;
import com.gated.dao.UserDao;
import com.gated.model.Complaint;

@WebServlet("/Allcomplaints")
public class AdminAllComplaintss extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AdminDao ado=new AdminDao();
		List<Complaint> allComplaints = ado.getAllComplaints();
		request.setAttribute("AllComplaints", allComplaints);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("AllComplaints.jsp");
		requestDispatcher.forward(request, response);
	}

}
