//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q2 - Inheritance

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company){
        super(registrationNumber, capacity, baseFare);
        this.company = company;

    }

    public String getCompany(){
        return company;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "\nCompany: " + company;
    }

    
}
