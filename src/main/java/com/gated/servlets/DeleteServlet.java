package com.gated.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.gated.dao.UserDao;
@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int userId = Integer.parseInt(request.getParameter("id"));
		UserDao uad= new UserDao();
		uad.deleteComplaint(userId);
		//response.sendRedirect("UpdateDelete.jsp");
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("UpdateDelete.jsp");
		requestDispatcher.forward(request, response);  
	}

}
