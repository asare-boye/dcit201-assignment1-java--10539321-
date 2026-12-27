public class Taxi extends Vehicle{
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airconditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    
}
