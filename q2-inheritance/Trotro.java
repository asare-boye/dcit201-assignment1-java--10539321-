//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q2 - Inheritance

public class Trotro extends Vehicle {
    public String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override 
    public double calculateFare(double km){
        return baseFare + 0.08 * km;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "\nRoute: " + route;
    }
}
