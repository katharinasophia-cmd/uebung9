package h2;

import java.util.ArrayList;

public class Bus {

	public ArrayList<Passenger> passengers;

	public Bus() {
		this.passengers = new ArrayList<>();
	}

	public void enterBus(Passenger p) {
		passengers.addLast(p);
	}

	public void exitBus() {

		for (int i = passengers.size() - 1; i >= 0; i--) {
			if (passengers.get(i).planned == passengers.get(i).visited) {
				passengers.remove(i);
			}
		}

	}

	public void nextStop(Passenger[] boarding) {
		for (int i = passengers.size() - 1; i >= 0; i--) {
			passengers.get(i).visited = passengers.get(i).visited + 1;
		}
		exitBus();

		for (int i = 0; i < boarding.length; i++) {
			enterBus(boarding[i]);
		}
	}

	public void nextStop() {
		for (int i = passengers.size() - 1; i >= 0; i--) {
			passengers.get(i).visited = passengers.get(i).visited + 1;
		}
		exitBus();
	}

	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> entfernt = new ArrayList<>();
		for (int i = passengers.size() - 1; i >= 0; i--) {
			if (passengers.get(i).ticket == false) {
				entfernt.addLast(passengers.get(i));
				passengers.remove(i);
			}
		}
		return entfernt;

	}

	public void transferPassengers(Bus otherBus, String[] passengerNames) {

		for (int i = passengers.size() - 1; i >= 0; i--) {
			Passenger p = passengers.get(i);

			for (int j = 0; j < passengerNames.length; j++) {
				if (p.name.equals(passengerNames[j])) {
					passengers.remove(i);
					otherBus.enterBus(p);
					break;
				}
			}
		}
	}

}