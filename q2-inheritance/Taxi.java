//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q2 - Inheritance

public class Taxi extends Vehicle{
    private boolean airConditioned;
    

    public Taxi(String registrationNumber, double baseFare, boolean airconditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if (airConditioned){
            fare+= fare * 0.20;
        }
        return fare;
    }

    @Override 
    public String getDetails(){
        if(airConditioned){
            return super.getDetails() + "\nA/C: Yes";
        }else{
            return super.getDetails() + "\nA/C: No";  
        }
    }
}
