//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q2 - Inheritance

public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] fleetOfCars = {
            new Trotro("GA-1001-10", 12, 4.0, "Dodowa - Madina - Accra"),
            new Taxi("NR-333-15", 8.0, true),
            new Taxi("AS-212-S", 8.0, false),
            new IntercityBus("GT-66-25", 30, 100.0, "STC"),
            new VipBus("VR-456-26", 40, 120.0, "O.A Travel and Tours", true),
            new VipBus("GC-876-20", 40, 120.0, "VIP Jeoun", false)

        };

        double tripDistance = 20.0;
        System.out.println("Transport Fares for a " + tripDistance + "km jorney\n");
        for (Vehicle v : fleetOfCars){
            System.out.printf("%s \nTransportation Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(tripDistance), "\n");
        }
    }
}
