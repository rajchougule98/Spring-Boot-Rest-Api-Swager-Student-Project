package com.cjc.app.model;

import javax.persistence.Entity;
import javax.persistence.Id;


@Entity
public class Student {

	@Id
	private Integer rollno;
	private String name;
	private String address;
	private Float mobileNo;
	private Integer pinCode;
	public Integer getRollno() {
		return rollno;
	}
	public void setRollno(Integer rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Float getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(Float mobileNo) {
		this.mobileNo = mobileNo;
	}
	public Integer getPinCode() {
		return pinCode;
	}
	public void setPinCode(Integer pinCode) {
		this.pinCode = pinCode;
	}
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", address=" + address + ", mobileNo=" + mobileNo
				+ ", pinCode=" + pinCode + "]";
	}
	
}
