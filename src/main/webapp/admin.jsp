<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - Gated Community Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🛡️ Admin Dashboard</h1>
            <p class="subtitle">Welcome, <%= session.getAttribute("userName") != null ? session.getAttribute("userName") : "Administrator" %>! Manage community complaints and users</p>
        </div>

        <div class="nav">
            <a href="admin.jsp">Dashboard</a>
            <a href="ManageUsers">Manage Users</a>
            <a href="AdminStats">Statistics</a>
            <a href="index.html" onclick="return confirm('Are you sure you want to logout?')">Logout</a>
        </div>

        <div class="dashboard-grid">
            <div class="card">
                <h3>📋 All Complaints</h3>
                <p>View and manage all community complaints</p>
                <form action="Allcomplaints" method="post" style="margin: 0;">
                    <button type="submit" class="btn">View All Complaints</button>
                </form>
            </div>

            <div class="card">
                <h3>👥 User Management</h3>
                <p>Manage community residents and their accounts</p>
                <form action="ManageUsers" method="post" style="margin: 0;">
                    <button type="submit" class="btn btn-secondary">Manage Users</button>
                </form>
            </div>

            <div class="card">
                <h3>🔍 Search Complaints</h3>
                <p>Search and filter complaints by various criteria</p>
                <form action="SearchComplaints" method="post" style="margin: 0;">
                    <button type="submit" class="btn btn-warning">Search & Filter</button>
                </form>
            </div>

            <div class="card">
                <h3>📊 Reports & Analytics</h3>
                <p>View detailed statistics and generate reports</p>
                <form action="AdminStats" method="post" style="margin: 0;">
                    <button type="submit" class="btn btn-success">View Statistics</button>
                </form>
            </div>
        </div>

        <div class="card">
            <h3>⚡ Quick Actions</h3>
            <div class="action-buttons">
                <form action="Allcomplaints" method="post" style="display: inline;">
                    <button type="submit" class="btn btn-sm">View Pending</button>
                </form>
                <form action="ExportComplaints" method="post" style="display: inline;">
                    <button type="submit" class="btn btn-secondary btn-sm">Export Data</button>
                </form>
                <form action="BulkUpdate" method="get" style="display: inline;">
                    <button type="submit" class="btn btn-warning btn-sm">Bulk Operations</button>
                </form>
            </div>
        </div>

        <div class="card">
            <h3>📈 System Overview</h3>
            <div class="dashboard-grid">
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Total Users</div>
                </div>
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Total Complaints</div>
                </div>
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Pending Review</div>
                </div>
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Resolved Today</div>
                </div>
            </div>
        </div>

        <div class="card">
            <h3>🎯 Admin Guidelines</h3>
            <ul style="color: var(--gray-600); line-height: 1.8; padding-left: 1.5rem;">
                <li>Review and respond to complaints within 24 hours</li>
                <li>Update complaint status regularly to keep residents informed</li>
                <li>Use bulk operations for efficient management</li>
                <li>Generate monthly reports for community meetings</li>
                <li>Maintain user privacy and data security</li>
            </ul>
        </div>
    </div>
</body>
</html>