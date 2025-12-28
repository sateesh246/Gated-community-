<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Submit Complaint - Gated Community Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>📝 Submit New Complaint</h1>
            <p class="subtitle">Report issues or concerns in your community</p>
        </div>

        <div class="nav">
            <a href="user.jsp">Back to Dashboard</a>
            <a href="AddComplaint.jsp">New Complaint</a>
            <a href="index.html">Logout</a>
        </div>

        <div class="card">
            <div class="form-container">
                <h2 style="text-align: center; margin-bottom: 2rem; color: #4a5568;">Complaint Details</h2>
                
                <form action="Complaint" method="post" onsubmit="return validateComplaintForm()">
                    <div class="form-group">
                        <label for="userName">Your Name</label>
                        <input type="text" id="userName" name="userName" 
                               value="<%= session.getAttribute("userName") != null ? session.getAttribute("userName") : "" %>" 
                               placeholder="Enter your name" required readonly>
                    </div>
                    
                    <div class="form-group">
                        <label for="flatNo">Flat/Unit Number</label>
                        <input type="text" id="flatNo" name="flatNo" placeholder="e.g., A-101, B-205" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="complaintType">Complaint Category</label>
                        <select id="complaintType" name="complaintType" onchange="updateComplaintText()">
                            <option value="">Select category</option>
                            <option value="maintenance">Maintenance Issue</option>
                            <option value="security">Security Concern</option>
                            <option value="noise">Noise Complaint</option>
                            <option value="parking">Parking Issue</option>
                            <option value="utilities">Utilities Problem</option>
                            <option value="cleanliness">Cleanliness Issue</option>
                            <option value="other">Other</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="complaint">Detailed Description</label>
                        <textarea id="complaint" name="complaint" rows="5" 
                                placeholder="Please provide a detailed description of the issue, including location and any relevant details..." required></textarea>
                    </div>
                    
                    <div class="form-group">
                        <label for="urgency">Urgency Level</label>
                        <select id="urgency" name="urgency" onchange="updateDays()">
                            <option value="low">Low - Can wait a week</option>
                            <option value="medium" selected>Medium - Should be resolved in 3-5 days</option>
                            <option value="high">High - Needs attention within 1-2 days</option>
                            <option value="urgent">Urgent - Immediate attention required</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="noOfDays">Expected Resolution Time (Days)</label>
                        <input type="number" id="noOfDays" name="noOfDays" value="5" min="1" max="30" required>
                        <small style="color: #718096;">How many days do you expect this issue to take for resolution?</small>
                    </div>
                    
                    <div class="form-group">
                        <label for="contactMethod">Preferred Contact Method</label>
                        <select id="contactMethod" name="contactMethod">
                            <option value="system">System Notifications</option>
                            <option value="phone">Phone Call</option>
                            <option value="email">Email</option>
                            <option value="visit">In-Person Visit</option>
                        </select>
                    </div>
                    
                    <div class="form-group" style="text-align: center;">
                        <button type="submit" class="btn">Submit Complaint</button>
                        <a href="user.jsp" class="btn btn-secondary" style="margin-left: 1rem;">Cancel</a>
                    </div>
                </form>
            </div>
        </div>

        <div class="card">
            <h3 style="color: #4a5568; margin-bottom: 1rem;">💡 Tips for Effective Complaints</h3>
            <ul style="color: #718096; line-height: 1.6;">
                <li><strong>Be Specific:</strong> Include exact location, time, and nature of the problem</li>
                <li><strong>Provide Context:</strong> Explain how the issue affects you or the community</li>
                <li><strong>Be Reasonable:</strong> Set realistic expectations for resolution time</li>
                <li><strong>Follow Up:</strong> Check the status of your complaint regularly</li>
                <li><strong>Be Respectful:</strong> Maintain a professional tone in your description</li>
            </ul>
        </div>
    </div>

    <script>
        function updateDays() {
            const urgency = document.getElementById('urgency').value;
            const daysInput = document.getElementById('noOfDays');
            
            switch(urgency) {
                case 'urgent':
                    daysInput.value = 1;
                    break;
                case 'high':
                    daysInput.value = 2;
                    break;
                case 'medium':
                    daysInput.value = 5;
                    break;
                case 'low':
                    daysInput.value = 7;
                    break;
            }
        }
        
        function updateComplaintText() {
            const category = document.getElementById('complaintType').value;
            const textarea = document.getElementById('complaint');
            
            const templates = {
                'maintenance': 'Maintenance issue in/near [location]. The problem is [describe issue]. This affects [impact on residents].',
                'security': 'Security concern regarding [describe situation]. Location: [specific area]. Time observed: [when].',
                'noise': 'Noise complaint from [source/location]. Type of noise: [describe]. Occurring at: [time/frequency].',
                'parking': 'Parking issue at [location]. Problem: [describe issue]. Affects: [impact].',
                'utilities': 'Utilities problem with [water/electricity/gas/internet]. Location: [area affected]. Issue: [describe].',
                'cleanliness': 'Cleanliness issue at [location]. Problem: [describe condition]. Needs: [required action].'
            };
            
            if (templates[category]) {
                textarea.placeholder = templates[category];
            }
        }
        
        function validateComplaintForm() {
            const complaint = document.getElementById('complaint').value.trim();
            const flatNo = document.getElementById('flatNo').value.trim();
            
            if (complaint.length < 10) {
                alert('Please provide a more detailed description (at least 10 characters).');
                return false;
            }
            
            if (!flatNo.match(/^[A-Za-z0-9\-\/]+$/)) {
                alert('Please enter a valid flat number (e.g., A-101, B-205).');
                return false;
            }
            
            return true;
        }
    </script>
</body>
</html>