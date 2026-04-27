package com.demo;

import java.util.Arrays;

public class FriendInfo {
	private int id;
    private String name;
    private String lastname;
    private String[] hobbies;
    private String mobno;
    private String email;
    private String bdate;
    private String address;
	public FriendInfo() {
		super();
	}
	public FriendInfo(int id, String name, String lastname, String[] hobbies, String mobno, String email, String bdate,
			String address) {
		super();
		this.id = id;
		this.name = name;
		this.lastname = lastname;
		this.hobbies = hobbies;
		this.mobno = mobno;
		this.email = email;
		this.bdate = bdate;
		this.address = address;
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
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String[] getHobbies() {
		return hobbies;
	}
	public void setHobbies(String[] hobbies) {
		this.hobbies = hobbies;
	}
	public String getMobno() {
		return mobno;
	}
	public void setMobno(String mobno) {
		this.mobno = mobno;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getBdate() {
		return bdate;
	}
	public void setBdate(String bdate) {
		this.bdate = bdate;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "FriendInfo [id=" + id + ", name=" + name + ", lastname=" + lastname + ", hobbies="
				+ Arrays.toString(hobbies) + ", mobno=" + mobno + ", email=" + email + ", bdate=" + bdate + ", address="
				+ address + "]";
	}

}
