package com.serialization_10_01_2026;

import java.io.Serializable;

public class Studentfile implements Serializable{
	int id;
	String name;
	String email;
	long mobno; 
	
	public Studentfile(int id, String name, String email, long mobno) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.mobno = mobno;
		
	}

}