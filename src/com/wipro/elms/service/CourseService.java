package com.wipro.elms.service;

import java.util.ArrayList;

import com.wipro.elms.entity.Course;
import com.wipro.elms.entity.Enrollment;
import com.wipro.elms.entity.Lesson;
import com.wipro.elms.entity.Student;
import com.wipro.elms.util.CourseNotFoundException;
import com.wipro.elms.util.InvalidEnrollmentException;
import com.wipro.elms.util.StudentNotFoundException;

public class CourseService {
	    private ArrayList<Student> students;
	    private ArrayList<Course> courses;
	    private ArrayList<Lesson> lessons;
	    private ArrayList<Enrollment> enrollments;
	public CourseService(ArrayList<Student>students, ArrayList<Course> courses,	ArrayList<Lesson> lessons,	ArrayList<Enrollment> enrollments)
	{
		this.students=students;
		this.courses=courses;
		this.lessons=lessons;
		this.enrollments=enrollments;
	}
	
	public void addStudent(Student s) {
		students.add(s);
	}
	public Student findStudent(String studentId) throws StudentNotFoundException
	{
		for(Student s:students)
		{
			if(s.getStudentId()==studentId)
			{
				return s;
			}
		}
		throw new StudentNotFoundException();
	}
	public void addCourse(Course c)
	{
		courses.add(c);
	}
	public Course findCourse(String courseId) throws CourseNotFoundException
	{
		for(Course c:courses)
		{
			if(c.getCourseId().equals(courseId))
			{
				return c;
			}
		}
		throw new CourseNotFoundException();
	}
	public void addLesson(Lesson lesson) throws	CourseNotFoundException
	{
		findCourse(lesson.getCourseId());
		lessons.add(lesson);
	}
	public void enrollStudent(String enrollmentId,String studentId, String courseId) throws	StudentNotFoundException,CourseNotFoundException,InvalidEnrollmentException
	{
		findStudent(studentId);
		findCourse(courseId);
		for(Enrollment e:enrollments)
		{
			if(e.getStudentId().equals(studentId)&& e.getCourseId().equals(courseId))
			{
				throw new InvalidEnrollmentException();
			}
		}
		 Enrollment e = new Enrollment(enrollmentId,
                 studentId,
                 courseId);

         e.setCompletedLessons(0);
         e.setProgressPercentage(0);

         enrollments.add(e);
	}
	public void updateProgress(String studentId,String courseId, int completedLessons) throws InvalidEnrollmentException{
		 int totalLessons = 0;

	        for(Lesson l : lessons) {
	            if(l.getCourseId().equals(courseId))
	                totalLessons++;
	        }
	        
	        if(completedLessons > totalLessons) {
	            throw new InvalidEnrollmentException();
	        }
	        for(Enrollment e : enrollments) {
	            if(e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId)) {
	                e.setCompletedLessons(completedLessons);
	                double progress =(completedLessons * 100.0) / totalLessons;
	                e.setProgressPercentage(progress);
	                return;
	            }
	        }
	        throw new InvalidEnrollmentException();
	}
	public double getProgress(String studentId,String courseId) throws	InvalidEnrollmentException{
		for(Enrollment e : enrollments)
		{
			if(e.getStudentId().equals(studentId)&&e.getCourseId().equals(courseId))
			{
				return e.getProgressPercentage();
			}
		}
		throw new InvalidEnrollmentException();
	}
	public ArrayList<Enrollment> getStudentEnrollments(String studentId) throws StudentNotFoundException{
		findStudent(studentId);
		ArrayList<Enrollment>res =new ArrayList<>();
		for(Enrollment e:enrollments)
		{
			if(e.getStudentId().equals(studentId))
			{
				res.add(e);
			}
		}
		return res;
	}
	public String generateCourseReport(String courseId) {
		try {
			Course course =findCourse(courseId);
			int l=0;
			int s=0;
			double pro=0;
			
			for(Lesson lesson:lessons)
			{
				if(lesson.getCourseId().equals(courseId))
				{
					l++;
				}
			}
			
			for(Enrollment enroll:enrollments)
			{
				if(enroll.getCourseId().equals(courseId))
				{
					s++;
					pro=pro+enroll.getProgressPercentage();
				}
			}
			double avg=pro/s;
			return "Course ID : " + course.getCourseId() + "\nSubject : " + course.getTitle() + "\nLessons : " + l + "\nEnrolled Students : " + s + "\nAverage Progress : "+avg;
			
		}catch(CourseNotFoundException e)
		{
			return e.toString();
		}
	
		
	}
}
