package uis;

import java.util.ArrayList;
import uis.Course;

public class Lecturer extends ResearchAssociate {
	public ArrayList<Course> courses = new ArrayList<Course>();

	Lecturer(int ssNo, String name, String email, String fieldOfStudy, Course first) {
		super(ssNo, name, email, fieldOfStudy);
		throw new UnsupportedOperationException();
	}

	void teach(Course course) {
		throw new UnsupportedOperationException();
	}
}