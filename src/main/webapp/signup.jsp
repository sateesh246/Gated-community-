<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign Up - Gated Community Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🏘️ Join Our Community</h1>
            <p class="subtitle">Create your account to get started</p>
        </div>

        <div class="nav">
            <a href="index.html">Login</a>
            <a href="signup.jsp">Sign Up</a>
        </div>

        <div class="card">
            <div class="form-container">
                <h2 style="text-align: center; margin-bottom: 2rem; color: #4a5568;">Create Account</h2>
                
                <form action="signup" method="post" onsubmit="return validateForm()">
                    <div class="form-group">
                        <label for="userName">Username</label>
                        <input type="text" id="userName" name="userName" placeholder="Choose a unique username" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" id="password" name="password" placeholder="Create a strong password" required minlength="6">
                    </div>
                    
                    <div class="form-group">
                        <label for="Cnfpassword">Confirm Password</label>
                        <input type="password" id="Cnfpassword" name="Cnfpassword" placeholder="Confirm your password" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="role">Role</label>
                        <select id="role" name="role" required>
                            <option value="">Select your role</option>
                            <option value="user">Resident (User)</option>
                            <option value="admin">Administrator</option>
                        </select>
                    </div>
                    
                    <div class="form-group" style="text-align: center;">
                        <button type="submit" class="btn">Create Account</button>
                    </div>
                </form>
                
                <div style="text-align: center; margin-top: 1.5rem;">
                    <p>Already have an account? <a href="index.html" style="color: #667eea; text-decoration: none; font-weight: 600;">Login here</a></p>
                </div>
            </div>
        </div>
    </div>

    <script>
        function validateForm() {
            const password = document.getElementById('password').value;
            const confirmPassword = document.getElementById('Cnfpassword').value;
            
            if (password !== confirmPassword) {
                alert('Passwords do not match!');
                return false;
            }
            
            if (password.length < 6) {
                alert('Password must be at least 6 characters long!');
                return false;
            }
            
            return true;
        }
    </script>
</body>
</html>