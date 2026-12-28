//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q2 - Inheritance

public class Taxi extends Vehicle{
    private boolean airConditioned;
    

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if (airConditioned == true){
            return fare * 1.20;
        }else{
            return super.calculateFare(km);
        }
    }

    @Override 
    public String getDetails(){
        if(airConditioned == true){
            return super.getDetails() + "\nA/C: Yes";
        }else{
            return super.getDetails() + "\nA/C: No";  
        }
    }
}
