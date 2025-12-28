package com.gated.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

import com.gated.dao.AdminDao;

@WebServlet("/AdminStats")
public class AdminStatsServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        AdminDao adminDao = new AdminDao();
        
        // Get complaint statistics
        Map<String, Integer> complaintStats = adminDao.getComplaintStatistics();
        int totalUsers = adminDao.getTotalUsersCount();
        int totalComplaints = adminDao.getTotalComplaintsCount();
        
        request.setAttribute("complaintStats", complaintStats);
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalComplaints", totalComplaints);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("AdminStats.jsp");
        dispatcher.forward(request, response);
    }
}