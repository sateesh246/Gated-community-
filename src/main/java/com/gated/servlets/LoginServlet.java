package com.gated.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.gated.dao.UserDao;
import com.gated.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		//String role=request.getParameter("role");
		User user=new User(userName,password);
		UserDao userDao=new UserDao();
		int isValid=userDao.validateUserAdmin(user);
		if(isValid==1) {
			HttpSession session = request.getSession();
			session.setAttribute("userName", user.getUserName());
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("user.jsp");
			requestDispatcher.forward(request,response);
		}
		else if(isValid==2) {
			HttpSession session = request.getSession();
			session.setAttribute("userName", user.getUserName());
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("admin.jsp");
			requestDispatcher.forward(request,response);
		}
		else {
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
		requestDispatcher.forward(request,response);
		}

}

}
