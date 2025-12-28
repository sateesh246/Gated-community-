package com.gated.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.gated.model.Complaint;
import com.gated.model.User;
import com.gated.utils.Constants;
import com.gated.utils.DBConnection;

public class AdminDao {
	public List<Complaint> getAllComplaints(){
		List<Complaint> complaints=new ArrayList<Complaint>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_All_COMPLAINTS);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				String userNamee = resultSet.getString(1);
				int noOfDays = resultSet.getInt(2);
				String complaint = resultSet.getString(3);
				String flatNo = resultSet.getString(4);
				String status = resultSet.getString(5);
				int id = resultSet.getInt(6);
				Complaint cp=new Complaint(userNamee, noOfDays, complaint, flatNo,status,id);
				complaints.add(cp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return complaints;
	}
	
	public void updateStatus(Complaint cmp) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_COMPLAINT_BY_ADMIN);
			statement.setString(1, cmp.getStatus());
			statement.setInt(2, cmp.getId());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<User>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_ALL_USERS);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				String userName = resultSet.getString(1);
				String password = resultSet.getString(2);
				String role = resultSet.getString(3);
				User user = new User(userName, password, role);
				users.add(user);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return users;
	}
	
	public void deleteUser(String userName) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.DELETE_USER);
			statement.setString(1, userName);
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void updateUser(User user) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_USER);
			statement.setString(1, user.getPassword());
			statement.setString(2, user.getRole());
			statement.setString(3, user.getUserName());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Complaint> searchComplaints(String searchQuery) {
		List<Complaint> complaints = new ArrayList<Complaint>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.SEARCH_COMPLAINTS);
			String searchPattern = "%" + searchQuery + "%";
			statement.setString(1, searchPattern);
			statement.setString(2, searchPattern);
			statement.setString(3, searchPattern);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				String userName = resultSet.getString(1);
				int noOfDays = resultSet.getInt(2);
				String complaint = resultSet.getString(3);
				String flatNo = resultSet.getString(4);
				String status = resultSet.getString(5);
				int id = resultSet.getInt(6);
				Complaint cp = new Complaint(userName, noOfDays, complaint, flatNo, status, id);
				complaints.add(cp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return complaints;
	}
	
	public Map<String, Integer> getComplaintStatistics() {
		Map<String, Integer> stats = new HashMap<String, Integer>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_COMPLAINT_STATS);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				String status = resultSet.getString(1);
				int count = resultSet.getInt(2);
				stats.put(status != null ? status : "raised", count);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return stats;
	}
	
	public int getTotalUsersCount() {
		int count = 0;
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*) FROM registers");
			ResultSet resultSet = statement.executeQuery();
			if(resultSet.next()) {
				count = resultSet.getInt(1);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return count;
	}
	
	public int getTotalComplaintsCount() {
		int count = 0;
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*) FROM complaints");
			ResultSet resultSet = statement.executeQuery();
			if(resultSet.next()) {
				count = resultSet.getInt(1);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return count;
	}
}

