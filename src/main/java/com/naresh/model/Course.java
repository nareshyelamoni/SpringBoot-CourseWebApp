package com.naresh.model;

public class Course {
	private Integer cId;
	
	private String cName;
	
	private Double cPrice;

	public Integer getcId() {
		return cId;
	}

	public String getcName() {
		return cName;
	}

	public Double getcPrice() {
		return cPrice;
	}

	public void setcId(Integer cId) {
		this.cId = cId;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public void setcPrice(Double cPrice) {
		this.cPrice = cPrice;
	}

	public Course(Integer cId, String cName, Double cPrice) {
		super();
		this.cId = cId;
		this.cName = cName;
		this.cPrice = cPrice;
	}

	public Course() {
		super();
		System.out.println("course object created");
	}
	
}
