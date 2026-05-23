package com.Zoho_CRM.entity;

import javax.persistence.Entity;

import javax.persistence.*;

@Entity
@Table(name="leads")
public class Lead {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="first_name",nullable=false,length=50)
	private String fname;
	@Column(name="last_name",nullable=false,length=50)
	private String lname;
	@Column(name="email",nullable=false,length=50)
	private String email;
	@Column(name="mobile",nullable=false,length=50)
	private Long mobile;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getMobile() {
		return mobile;
	}
	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}

}

