package com.gated.utils;

public class Constants {
	public static final String URL="jdbc:mysql://localhost:3306/gatedCommunity";
	public static final String USERNAME="root";
	public static final String PASSWORD="root";
	public static final String INSERT_USER="INSERT INTO registers VALUES(?,?,?)";
	public static final String GET_USER="SELECT * FROM registers WHERE userName=?";
	public static final String INSERT_USERCOMPLAINT="insert into complaints(username,noOfDays,complaint,flatNo) values(?,?,?,?)";
	public static final String GET_SPECIFIC_USER_COMPLAINTS_RAISED="select * from complaints where username=? and status=?";
	public static final String UPDATE_COMPLAINT="UPDATE complaints SET username=? , noOfDays=? , complaint=? , flatNo=? WHERE id=?";
	public static final String GET_COMPLAINT="select * from complaints where id=?";
	public static final String GET_All_COMPLAINTS="select * from complaints";
	public static final String GET_SPECIFIC_USER_COMPLAINTS_CLOSED="select * from complaints where username=? and status=?";
	public static final String DELETE_COMPLAINT="delete from complaints where id=?";
	public static final String UPDATE_COMPLAINT_BY_ADMIN="update complaints set status=? where id=?";
	public static final String GET_ALL_USERS="SELECT * FROM registers";
	public static final String DELETE_USER="DELETE FROM registers WHERE userName=?";
	public static final String UPDATE_USER="UPDATE registers SET password=?, role=? WHERE userName=?";
	public static final String GET_COMPLAINT_STATS="SELECT status, COUNT(*) as count FROM complaints GROUP BY status";
	public static final String SEARCH_COMPLAINTS="SELECT * FROM complaints WHERE complaint LIKE ? OR userName LIKE ? OR flatNo LIKE ?";
}
