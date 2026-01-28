package com.klu;

public class Course {
	String CourseName;
	int duration;
	public Course(String courseName, int duration) {
		super();
		CourseName = courseName;
		this.duration = duration;
	}
	public String getCourseName() {
		return CourseName;
	}
	public int getDuration() {
		return duration;
	}

}
