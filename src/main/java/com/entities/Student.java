package com.entities;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity

public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int stud_id;
	private String sname;
	private String city;
	private String sur_name;
	private String email;
	
	@OneToOne
	Laptop laptop;
	
	public Student() {
		
	}
	
	



	public Student(int stud_id, String sname, String city, String sur_name, String email, Laptop laptop) {
		super();
		this.stud_id = stud_id;
		this.sname = sname;
		this.city = city;
		this.sur_name = sur_name;
		this.email = email;
		this.laptop = laptop;
	}


	public int getStud_id() {
		return stud_id;
	}

	public void setStud_id(int stud_id) {
		this.stud_id = stud_id;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getSur_name() {
		return sur_name;
	}

	public void setSur_name(String sur_name) {
		this.sur_name = sur_name;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public Laptop getLaptop() {
		return laptop;
	}

	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}





	@Override
	public String toString() {
		return "Student [stud_id=" + stud_id + ", sname=" + sname + ", city=" + city + ", sur_name=" + sur_name
				+ ", email=" + email + ", laptop=" + laptop + "]";
	}


	
	

}
