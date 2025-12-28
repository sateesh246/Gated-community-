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
import com.gated.model.Complaint;

@WebServlet("/SearchComplaints")
public class SearchComplaintsServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String searchQuery = request.getParameter("searchQuery");
        String statusFilter = request.getParameter("statusFilter");
        
        AdminDao adminDao = new AdminDao();
        List<Complaint> complaints;
        
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            complaints = adminDao.searchComplaints(searchQuery);
        } else {
            complaints = adminDao.getAllComplaints();
        }
        
        request.setAttribute("AllComplaints", complaints);
        request.setAttribute("searchQuery", searchQuery);
        request.setAttribute("statusFilter", statusFilter);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("SearchComplaints.jsp");
        dispatcher.forward(request, response);
    }
}