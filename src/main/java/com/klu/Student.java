package com.klu;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
	//Non-primitive
	Course c1;
	//primitive
	int Sid;
	String SName;
	String gender;
	double SCgpa;
	//wrapper classes
	Integer Sage;
	Float Smarks;
	//arrays data
	String[] Sisubjects;
	//collection framework
	List<String> cFriends;
	Set<String> fHeroNames;
	Map<String, Integer> SemMarks;
	public Student(Course c1, int sid, String sName, String gender, double sCgpa, Integer sage, Float smarks,
			String[] sisubjects, List<String> cFriends, Set<String> fHeroNames, Map<String, Integer> semMarks) {
		this.c1 = c1;
		Sid = sid;
		SName = sName;
		this.gender = gender;
		SCgpa = sCgpa;
		Sage = sage;
		Smarks = smarks;
		Sisubjects = sisubjects;
		this.cFriends = cFriends;
		this.fHeroNames = fHeroNames;
		SemMarks = semMarks;
	}
	public void display() {
		System.out.println("Student details are:");
		System.out.println("id:"+Sid);
		System.out.println("Name:"+SName);
		System.out.println("Gender:"+gender);
		System.out.println("Marks:"+Smarks);
		System.out.println("C.G.P.A:"+SCgpa);
		System.out.println("Age:"+Sage);
		System.out.println("Student intrested subjects are:");
		for(String s1:Sisubjects)
		{
			System.out.println(s1);
		}
		System.out.println("Student Close Friends are:"+cFriends);
		System.out.println("Student favourite Hero names:"+fHeroNames);
		System.out.println("Student Sem Wise Marks:"+SemMarks);
		System.out.println("Course Name:"+c1.getCourseName()+"complete in"+c1.getDuration()+"months");
	}
	
	

}
