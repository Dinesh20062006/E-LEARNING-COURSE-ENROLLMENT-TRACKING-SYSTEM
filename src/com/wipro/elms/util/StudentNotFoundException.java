package com.wipro.elms.util;

public class StudentNotFoundException extends Exception{
		String msg="Invalid Stiudent ID";
		public String toString()
		{
			return msg;
		}
}
