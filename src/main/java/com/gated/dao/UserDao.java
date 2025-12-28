package com.gated.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.gated.model.Complaint;
import com.gated.model.User;
import com.gated.utils.Constants;
import com.gated.utils.DBConnection;

public class UserDao {
	public void saveUser(User user){
		Connection connection;
		try {
			connection = DBConnection.getConnection();
		    PreparedStatement statement = connection.prepareStatement(Constants.INSERT_USER);
		    statement.setString(1, user.getUserName());
		    statement.setString(2, user.getPassword());
		    statement.setString(3, user.getRole());
		    statement.executeUpdate();
		}catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	public int  validateUserAdmin(User user) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_USER);
			statement.setString(1,user.getUserName());
			ResultSet set = statement.executeQuery();
			String userName=null;
			String password=null;
			String role=null;
			while(set.next()) {
				userName=set.getString(1);
				password=set.getString(2);
				role=set.getString(3);
			}
		 if(user.getUserName().equals(userName) && user.getPassword().equals(password) && role.equalsIgnoreCase("user")==true) {
			 return 1;
		 }
		 else if(user.getUserName().equals(userName) && user.getPassword().equals(password) && role.equalsIgnoreCase("admin")==true) {
			 return 2;
		 }
		 else return 0;
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}
	public void saveCompliant(Complaint complaint) {
		Connection connection;
		try {
			connection = DBConnection.getConnection();
		    PreparedStatement statement = connection.prepareStatement(Constants.INSERT_USERCOMPLAINT);
		    statement.setString(1, complaint.getUserName());
		    statement.setInt(2, complaint.getNoOfDays());
		    statement.setString(3,complaint.getComplaint() );
		    statement.setString(4, complaint.getFlatNo());
		    statement.executeUpdate();
		}catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	public List<Complaint> getAllComplaintsBySpecificUserAndRaised(String userName,String st){
		List<Complaint> complaints=new ArrayList<Complaint>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_SPECIFIC_USER_COMPLAINTS_RAISED);
			statement.setString(1, userName);
			statement.setString(2,st);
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
	public Complaint getComplaint(int cmpId) {
		Connection connection;
		Complaint cp = null;
		try {
			connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_COMPLAINT);
			statement.setInt(1, cmpId);
			ResultSet resultset = statement.executeQuery();
			while(resultset.next()){
				String userName = resultset.getString(2);
				int noOfDays = resultset.getInt(3);
				String complaint = resultset.getString(4);
				String flatNo = resultset.getString(5);
				String status = resultset.getString(6);
				int id = resultset.getInt(7);
				cp=new Complaint(userName, noOfDays, complaint, flatNo, status, id);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return cp;
	}
	
	public void updateComplaintDetails(Complaint complaint) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_COMPLAINT);
			statement.setString(1, complaint.getUserName());
			statement.setInt(2, complaint.getNoOfDays());
			statement.setString(3, complaint.getComplaint());
			statement.setString(4, complaint.getFlatNo());
			statement.setInt(5,complaint.getId());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Complaint> getAllComplaintsBySpecificUserAndClosed(String userName,String st){
		List<Complaint> complaints=new ArrayList<Complaint>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_SPECIFIC_USER_COMPLAINTS_CLOSED);
			statement.setString(1, userName);
			statement.setString(2, st);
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
	public void deleteComplaint(int id) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.DELETE_COMPLAINT);
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	

}
