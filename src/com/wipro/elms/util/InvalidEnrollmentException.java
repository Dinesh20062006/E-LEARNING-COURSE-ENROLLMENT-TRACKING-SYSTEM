package com.wipro.elms.util;

public class InvalidEnrollmentException extends Exception {
	String msg="Duplicate enrollment or incomplete data";
	public String toString()
	{
		return msg;
	}
}
