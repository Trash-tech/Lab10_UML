package uis;

import java.time.LocalDate;
import java.util.ArrayList;
import uis.Participation;

public class Project {
	String name;
	LocalDate start;
	LocalDate end;
	public ArrayList<Participation> members = new ArrayList<Participation>();

	Project(String name, LocalDate start, LocalDate end, Participation first) {
		throw new UnsupportedOperationException();
	}

	void addMember(ResearchAssociate person, int hours) {
		throw new UnsupportedOperationException();
	}
}