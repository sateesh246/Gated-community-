<%@ page import="java.util.*, com.gated.model.*" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Complaints - Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>📋 All Community Complaints</h1>
            <p class="subtitle">Welcome <%= session.getAttribute("userName") %>! Manage and track all complaints</p>
        </div>

        <div class="nav">
            <a href="admin.jsp">Admin Dashboard</a>
            <a href="Allcomplaints">Refresh</a>
            <a href="ExportComplaints">Export Data</a>
            <a href="index.html">Logout</a>
        </div>

        <div class="card">
            <div class="search-container">
                <input type="text" id="searchInput" class="search-input" placeholder="Search complaints by user, flat, or description..." onkeyup="filterTable()">
                <select id="statusFilter" onchange="filterTable()" class="form-group select" style="padding: 0.75rem; border: 2px solid #e2e8f0; border-radius: 8px;">
                    <option value="">All Status</option>
                    <option value="raised">Raised</option>
                    <option value="in-progress">In Progress</option>
                    <option value="resolved">Resolved</option>
                    <option value="closed">Closed</option>
                </select>
            </div>
        </div>

        <div class="card">
            <div class="table-container">
                <% 
                List<Complaint> cmpList = (List<Complaint>)request.getAttribute("AllComplaints");
                if (cmpList != null && !cmpList.isEmpty()) {
                %>
                <table id="complaintsTable">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Resident</th>
                            <th>Flat No.</th>
                            <th>Complaint</th>
                            <th>Expected Days</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for(Complaint cmp : cmpList) { %>
                        <tr>
                            <td><strong>#<%= cmp.getId() %></strong></td>
                            <td><%= cmp.getUserName() %></td>
                            <td><%= cmp.getFlatNo() %></td>
                            <td>
                                <div style="max-width: 300px; overflow: hidden; text-overflow: ellipsis;">
                                    <%= cmp.getComplaint().length() > 100 ? 
                                        cmp.getComplaint().substring(0, 100) + "..." : 
                                        cmp.getComplaint() %>
                                </div>
                            </td>
                            <td><%= cmp.getNoOfDays() %> days</td>
                            <td>
                                <span class="status-badge status-<%= cmp.getStatus() != null ? cmp.getStatus().toLowerCase().replace(" ", "-") : "raised" %>">
                                    <%= cmp.getStatus() != null ? cmp.getStatus() : "Raised" %>
                                </span>
                            </td>
                            <td>
                                <div class="action-buttons">
                                    <a href="updateComplaintStatus.jsp?id=<%= cmp.getId() %>" class="btn" style="padding: 0.5rem 1rem; font-size: 0.875rem;">
                                        Update Status
                                    </a>
                                    <a href="ViewComplaintDetails?id=<%= cmp.getId() %>" class="btn btn-secondary" style="padding: 0.5rem 1rem; font-size: 0.875rem;">
                                        View Details
                                    </a>
                                </div>
                            </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
                <% } else { %>
                <div style="text-align: center; padding: 3rem; color: #718096;">
                    <div style="font-size: 3rem; margin-bottom: 1rem;">📭</div>
                    <h3>No Complaints Found</h3>
                    <p>There are currently no complaints in the system.</p>
                </div>
                <% } %>
            </div>
        </div>

        <% if (cmpList != null && !cmpList.isEmpty()) { %>
        <div class="card">
            <h3 style="color: #4a5568; margin-bottom: 1rem;">📊 Quick Statistics</h3>
            <div class="dashboard-grid">
                <%
                int totalComplaints = cmpList.size();
                int raisedCount = 0, inProgressCount = 0, resolvedCount = 0, closedCount = 0;
                
                for(Complaint cmp : cmpList) {
                    String status = cmp.getStatus() != null ? cmp.getStatus().toLowerCase() : "raised";
                    switch(status) {
                        case "raised": raisedCount++; break;
                        case "in-progress": case "in progress": inProgressCount++; break;
                        case "resolved": resolvedCount++; break;
                        case "closed": closedCount++; break;
                        default: raisedCount++; break;
                    }
                }
                %>
                <div class="stat-card">
                    <div class="stat-number"><%= totalComplaints %></div>
                    <div class="stat-label">Total Complaints</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number" style="color: #e53e3e;"><%= raisedCount %></div>
                    <div class="stat-label">Raised</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number" style="color: #dd6b20;"><%= inProgressCount %></div>
                    <div class="stat-label">In Progress</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number" style="color: #38a169;"><%= resolvedCount + closedCount %></div>
                    <div class="stat-label">Resolved</div>
                </div>
            </div>
        </div>
        <% } %>

        <div class="card">
            <h3 style="color: #4a5568; margin-bottom: 1rem;">⚡ Bulk Actions</h3>
            <div class="action-buttons">
                <button onclick="markMultipleAsInProgress()" class="btn" style="background: linear-gradient(45deg, #dd6b20, #c05621);">
                    Mark Selected as In Progress
                </button>
                <button onclick="exportSelected()" class="btn btn-secondary">
                    Export Selected
                </button>
                <button onclick="selectAll()" class="btn" style="background: linear-gradient(45deg, #718096, #4a5568);">
                    Select All
                </button>
            </div>
        </div>
    </div>

    <script>
        function filterTable() {
            const searchInput = document.getElementById('searchInput').value.toLowerCase();
            const statusFilter = document.getElementById('statusFilter').value.toLowerCase();
            const table = document.getElementById('complaintsTable');
            const rows = table.getElementsByTagName('tr');

            for (let i = 1; i < rows.length; i++) {
                const row = rows[i];
                const cells = row.getElementsByTagName('td');
                let showRow = true;

                // Search filter
                if (searchInput) {
                    const searchText = (
                        cells[1].textContent + ' ' +  // Username
                        cells[2].textContent + ' ' +  // Flat No
                        cells[3].textContent         // Complaint
                    ).toLowerCase();
                    
                    if (!searchText.includes(searchInput)) {
                        showRow = false;
                    }
                }

                // Status filter
                if (statusFilter && showRow) {
                    const statusText = cells[5].textContent.toLowerCase().replace(/\s+/g, '-');
                    if (!statusText.includes(statusFilter)) {
                        showRow = false;
                    }
                }

                row.style.display = showRow ? '' : 'none';
            }
        }

        function markMultipleAsInProgress() {
            alert('Bulk status update feature will be implemented in the next version.');
        }

        function exportSelected() {
            alert('Export feature will be implemented in the next version.');
        }

        function selectAll() {
            alert('Select all feature will be implemented in the next version.');
        }

        // Auto-refresh every 30 seconds
        setTimeout(function() {
            location.reload();
        }, 30000);
    </script>
</body>
</html>