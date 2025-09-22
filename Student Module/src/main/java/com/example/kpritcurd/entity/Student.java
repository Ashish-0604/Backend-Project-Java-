package com.example.kpritcurd.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name="Student")
@Entity
public class Student {
	
@Id
	public int sid;
	public String sname;
	public int srollno;
	public String scollegename;
	public String scourse;


	
	public int getsid() {
		return sid;
	}
	public void setsid(int sid) {
		this.sid = sid;
	}
	public String getsname() {
		return sname;
	}
	public void setsname(String sname) {
		this.sname = sname;
	}

	public int getsrollno() {
		return srollno;
	}
	public void setsrollno(int srollno) {
		this.srollno = srollno;
	}
	
	public String getscollegename() {
		return scollegename;
	}
	public void setscollegename(String scollegename) {
		this.scollegename = scollegename;
	}
	
	public String getscourse() {
		return scourse;
	}
	public void setscourse(String scourse) {
		this.scourse = scourse;
	}
	

}
