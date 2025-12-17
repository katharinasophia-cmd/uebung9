package h2;

public class H2_main {

	    public static void main(String[] args) {

	        // Busse erstellen
	        Bus bus1 = new Bus();
	        Bus bus2 = new Bus();

	        // Passagiere erstellen
	        Passenger p1 = new Passenger("Anna", 2, false);
	        Passenger p2 = new Passenger("Ben", 1, false);
	        Passenger p3 = new Passenger("Clara", 3, true);
	        Passenger p4 = new Passenger("David", 1, true);

	        // Passagiere steigen in Bus 1 ein
	        bus1.enterBus(p1);
	        bus1.enterBus(p2);
	        bus1.enterBus(p3);

	        System.out.println("Start: Bus 1 hat " + bus1.passengers.size() + " Passagiere");

	        // Erste Haltestelle
	        bus1.nextStop();
	        System.out.println("Nach 1. Halt: Bus 1 hat " + bus1.passengers.size() + " Passagiere");

	        // Kontrolle ohne Ticket
	        System.out.println("Kontrolle ohne Ticket:");
	        System.out.println("Rausgeworfen: " + bus1.findPassengersWithoutTickets().size());
	        System.out.println("Bus 1 jetzt: " + bus1.passengers.size());

	        // Zweite Haltestelle mit neuem Passagier
	        Passenger[] boarding = { p4 };
	        bus1.nextStop(boarding);
	        System.out.println("Nach 2. Halt: Bus 1 hat " + bus1.passengers.size() + " Passagiere");

	        // Umsteigen von Bus 1 zu Bus 2
	        String[] umsteiger = { "Anna", "David" };
	        bus1.transferPassengers(bus2, umsteiger);

	        System.out.println("Nach Umsteigen:");
	        System.out.println("Bus 1: " + bus1.passengers.size() + " Passagiere");
	        System.out.println("Bus 2: " + bus2.passengers.size() + " Passagiere");
	    }
	}



