package uis;

import java.util.ArrayList;
import uis.ResearchAssociate;

public class Institute {
	String name;
	String address;
	public ArrayList<ResearchAssociate> staff = new ArrayList<ResearchAssociate>();

	Institute(String name, String address, ResearchAssociate first) {
		throw new UnsupportedOperationException();
	}

	void attach(ResearchAssociate person) {
		throw new UnsupportedOperationException();
	}
}