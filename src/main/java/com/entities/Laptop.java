package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Laptop {
	
	@Id
	int l_id;
	String lname;
	
	
	
	public Laptop() {
		super();
		
	}
	

	public Laptop(int l_id, String lname) {
		super();
		this.l_id = l_id;
		this.lname = lname;
	}
	



	public int getL_id() {
		return l_id;
	}


	public void setL_id(int l_id) {
		this.l_id = l_id;
	}


	public String getLname() {
		return lname;
	}


	public void setLname(String lname) {
		this.lname = lname;
	}


	@Override
	public String toString() {
		return "Laptop [l_id=" + l_id + ", lname=" + lname + "]";
	}
	
	
	
	
	

}
