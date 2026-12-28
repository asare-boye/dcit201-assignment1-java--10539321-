//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q2 - Inheritance

public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;

    }

    @Override 
    public double calculateFare(double km){
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails(){
        if(hasWifi){
            return super.getDetails() + "\nWiFi: Yes";
        }else{
            return super.getDetails() + "\nWiFi: No";
        }
    } 
}
