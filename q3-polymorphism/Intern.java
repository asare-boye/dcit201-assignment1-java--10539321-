//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q3 - Polymorphism

public class Intern extends Employee{
    public Intern(String name, String staffId){
        super(name, staffId, 1200.0);
    }

    @Override 
    public String getRole(){
        return "Intern";
    }
}
