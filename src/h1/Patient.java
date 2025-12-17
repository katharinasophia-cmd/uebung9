package h1;

public class Patient {

	public static Object p;
	private String name;
	private int prio;

	public Patient(String name, int prio) {

		this.name = name;
		this.prio = prio;
	}

	public int getPrio() {
		return prio;
	}

}
