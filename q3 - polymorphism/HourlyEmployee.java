//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q3 - Polymorphism

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked){
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }


    public double getHoursWorked(){
        return hoursWorked;
    }
    @Override
    public double calculatePay(){
        if(hoursWorked <= 160){
            return hoursWorked * hourlyRate;
        }else{
        double overtimeHours = hoursWorked - 160;
        return(160 * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
        }
    }

    @Override
    public String getRole(){
        return "Hourly";
    }
    
}
