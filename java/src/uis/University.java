package uis;

import java.util.ArrayList;
import uis.Faculty;
import uis.Employee;
import uis.Project;
import uis.Course;
import java.time.LocalDate;

public class University {
	private ArrayList<Faculty> faculties = new ArrayList<Faculty>();
	private ArrayList<Employee> employees = new ArrayList<Employee>();
	private ArrayList<Project> projects = new ArrayList<Project>();
	private ArrayList<Course> courses = new ArrayList<Course>();

	public University() {
		throw new UnsupportedOperationException();
	}

	public int employeeCount() {
		throw new UnsupportedOperationException();
	}

	private ResearchAssociate researcher(int id) {
		throw new UnsupportedOperationException();
	}

	private Project project(String name) {
		throw new UnsupportedOperationException();
	}

	public void addFaculty(String name, int dean, String dept, String address, int first) {
		throw new UnsupportedOperationException();
	}

	public void addInstitute(String fac, String dept, String address, int first) {
		throw new UnsupportedOperationException();
	}

	public void hire(Employee person, String fac, String dept) {
		throw new UnsupportedOperationException();
	}

	public void appointDean(String fac, int id) {
		throw new UnsupportedOperationException();
	}

	public void attach(int id, String fac, String dept) {
		throw new UnsupportedOperationException();
	}

	public void addProject(String name, LocalDate start, LocalDate end, int id, int hours) {
		throw new UnsupportedOperationException();
	}

	public void assign(String name, int id, int hours) {
		throw new UnsupportedOperationException();
	}

	public void addCourse(Course course, int id) {
		throw new UnsupportedOperationException();
	}

	public void assignCourse(int number, int id) {
		throw new UnsupportedOperationException();
	}

	public String summary() {
		throw new UnsupportedOperationException();
	}
}