package h1;

import java.util.ArrayList;

public class PrioListe {

	private ArrayList<Patient> myList;

	public PrioListe() {

		myList = new ArrayList<>();

	}

	public void addPatient(Patient p) {

		int prio = p.getPrio();
		int i;

		if (myList.isEmpty() == true) {
			myList.addFirst(p);
		}

		else {
			for (i = 0; i < myList.size(); i++) {

				if (prio < myList.get(i).getPrio()) {
					break;

				}
			}
			myList.add(i, p);

		}

	}

	public Patient getNextPatient() {

		Patient p = myList.getFirst();

		myList.removeFirst();

		return p;
	}

	public int getPosition(Patient p) {

		return myList.indexOf(p);
	}
}
