package com.campus.fold;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Activity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
private String name;
private String date;
private String venue;
private String time;
private String description;
private String category;
private String status;
public Activity() {
	super();
	// TODO Auto-generated constructor stub
}
public Activity(String name, String date, String venue, String time, String description, String status,
		String registrationLink) {
	super();
	this.name = name;
	this.date = date;
	this.venue = venue;
	this.time = time;
	this.description = description;
	this.status = status;
	this.registrationLink = registrationLink;
}

 
public Activity(String name, String date, String venue, String time, String description, String category, String status,
		String registrationLink) {
	super();
	this.name = name;
	this.date = date;
	this.venue = venue;
	this.time = time;
	this.description = description;
	this.category = category;
	this.status = status;
	this.registrationLink = registrationLink;
}
@Override
public String toString() {
	return "Activity [id=" + id + ", name=" + name + ", date=" + date + ", venue=" + venue + ", time=" + time
			+ ", description=" + description + ", category=" + category + ", status=" + status + ", registrationLink="
			+ registrationLink + "]";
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
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public String getVenue() {
	return venue;
}
public void setVenue(String venue) {
	this.venue = venue;
}
public String getTime() {
	return time;
}
public void setTime(String time) {
	this.time = time;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getRegistrationLink() {
	return registrationLink;
}
public void setRegistrationLink(String registrationLink) {
	this.registrationLink = registrationLink;
}
private String registrationLink;




}
