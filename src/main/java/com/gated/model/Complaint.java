package com.gated.model;

public class Complaint {
	private int id;
	private String userName;
	private int noOfDays;
	private String complaint;
	private String flatNo;
	private String status;
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Complaint(int id, String userName, int noOfDays, String complaint, String flatNo) {
		super();
		this.id = id;
		this.userName = userName;
		this.noOfDays = noOfDays;
		this.complaint = complaint;
		this.flatNo = flatNo;
	}

	public Complaint(String userName, int noOfDays, String complaint, String flatNo, String status, int id) {
		super();
		this.userName = userName;
		this.noOfDays = noOfDays;
		this.complaint = complaint;
		this.flatNo = flatNo;
		this.status = status;
		this.id=id;
	}

	public Complaint(int id, String status) {
		super();
		this.id = id;
		this.status = status;
	}

	public Complaint(String userName, int noOfDays, String complaint, String flatNo) {
		//super();
		this.userName = userName;
		this.noOfDays = noOfDays;
		this.complaint = complaint;
		this.flatNo = flatNo;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public int getNoOfDays() {
		return noOfDays;
	}
	public void setNoOfDays(int noOfDays) {
		this.noOfDays = noOfDays;
	}
	public String getComplaint() {
		return complaint;
	}
	public void setComplaint(String complaint) {
		this.complaint = complaint;
	}
	public String getFlatNo() {
		return flatNo;
	}
	public void setFlatNo(String flatNo) {
		this.flatNo = flatNo;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Complaint [id=" + id + ", userName=" + userName + ", noOfDays=" + noOfDays + ", complaint=" + complaint
				+ ", flatNo=" + flatNo + ", status=" + status + "]";
	}
	
}
