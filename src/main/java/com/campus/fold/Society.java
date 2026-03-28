package com.campus.fold;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Society {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String password;
	private String email;
	private String coordinatorName; 
	private String  presidentName;
    private String presidentClass;
    private String vicePresidentName;
    private String vicePresidentClass;
    public String getCoordinatorName() {
		return coordinatorName;
	}
	public void setCoordinatorName(String coordinatorName) {
		this.coordinatorName = coordinatorName;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPresidentName() {
		return presidentName;
	}
	public void setPresidentName(String presidentName) {
		this.presidentName = presidentName;
	}
	public String getPresidentClass() {
		return presidentClass;
	}
	public void setPresidentClass(String presidentClass) {
		this.presidentClass = presidentClass;
	}
	public String getVicePresidentName() {
		return vicePresidentName;
	}
	
	public String getVicePresidentClass() {
		return vicePresidentClass;
	}
	public void setVicePresidentName(String vicePresidentName) {
	    this.vicePresidentName = vicePresidentName;
	}

	public void setVicePresidentClass(String vicePresidentClass) {
	    this.vicePresidentClass = vicePresidentClass;
	}

	@Override
	public String toString() {
		return "Society [id=" + id + ", name=" + name + ", password=" + password + ", email=" + email
				+ ", coordinatorName=" + coordinatorName + ", presidentName=" + presidentName + ", presidentClass="
				+ presidentClass + ", VicePresidentName=" + vicePresidentName + ", VicePresidentClass="
				+ vicePresidentClass + "]";
	}
	public Society(String name, String password, String email) {
		super();
		this.name = name;
		this.password = password;
		this.email = email;
	}
	public Society() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
