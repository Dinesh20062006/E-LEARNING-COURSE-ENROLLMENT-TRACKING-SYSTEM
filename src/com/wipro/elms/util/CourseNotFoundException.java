package com.wipro.elms.util;

public class CourseNotFoundException extends Exception{
	String msg="Course ID doesnot exist";
	public String toString()
	{
		return msg;
	}
}
