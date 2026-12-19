package uis;

import java.util.ArrayList;
import uis.Institute;

public class Faculty {
	String name;
	public Employee dean;
	public ArrayList<Institute> institutes = new ArrayList<Institute>();

	Faculty(String name, Employee dean, Institute first) {
		throw new UnsupportedOperationException();
	}

	void addInstitute(Institute dept) {
		throw new UnsupportedOperationException();
	}

	Institute institute(String name) {
		throw new UnsupportedOperationException();
	}
}