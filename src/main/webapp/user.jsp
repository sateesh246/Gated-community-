<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Dashboard - Gated Community Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>👋 Welcome, <%= session.getAttribute("userName") != null ? session.getAttribute("userName") : "User" %>!</h1>
            <p class="subtitle">Manage your complaints and community requests</p>
        </div>

        <div class="nav">
            <a href="user.jsp">Dashboard</a>
            <a href="AddComplaint.jsp">New Complaint</a>
            <a href="index.html" onclick="return confirm('Are you sure you want to logout?')">Logout</a>
        </div>

        <div class="dashboard-grid">
            <div class="card">
                <h3>📝 Submit New Complaint</h3>
                <p>Report issues or concerns in your community</p>
                <a href="AddComplaint.jsp" class="btn">Add New Complaint</a>
            </div>

            <div class="card">
                <h3>👀 View My Complaints</h3>
                <p>Check the status of your submitted complaints</p>
                <form action="UserViewComplaint" method="post" style="margin: 0;">
                    <button type="submit" class="btn btn-secondary">View All Complaints</button>
                </form>
            </div>

            <div class="card">
                <h3>✏️ Manage Complaints</h3>
                <p>Update or cancel your pending complaints</p>
                <form action="UpdateCancelComplaint" method="post" style="margin: 0;">
                    <button type="submit" class="btn btn-warning">Manage Complaints</button>
                </form>
            </div>

            <div class="card">
                <h3>✅ Resolved Complaints</h3>
                <p>View your completed and closed complaints</p>
                <form action="closedComplaint" method="post" style="margin: 0;">
                    <button type="submit" class="btn btn-success">View Resolved</button>
                </form>
            </div>
        </div>

        <div class="card">
            <h3>📊 Quick Stats</h3>
            <div class="dashboard-grid">
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Total Complaints</div>
                </div>
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Pending</div>
                </div>
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">In Progress</div>
                </div>
                <div class="stat-card" style="text-align: center;">
                    <div class="stat-number">-</div>
                    <div class="stat-label">Resolved</div>
                </div>
            </div>
        </div>

        <div class="card">
            <h3>💡 Tips for Better Complaints</h3>
            <ul style="color: var(--gray-600); line-height: 1.8; padding-left: 1.5rem;">
                <li>Be specific about the issue and location</li>
                <li>Include relevant details like flat number and urgency</li>
                <li>Check existing complaints to avoid duplicates</li>
                <li>Follow up on pending complaints if needed</li>
            </ul>
        </div>
    </div>
</body>
</html>