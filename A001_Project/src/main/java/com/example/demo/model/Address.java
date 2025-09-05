package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
public class Address {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	private int address_id;
	
	private String address;
	
	private int u_id;
	
	public int getAddress_id() {
		return address_id;
	}
	public void setAddress_id(int address_id) {
		this.address_id = address_id;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getUid() {
		return u_id;
	}
	public void setUid(int uid) {
		this.u_id = uid;
	}

}
