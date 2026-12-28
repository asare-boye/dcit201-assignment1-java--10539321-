//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args){
        Employee[] staff = {
            new Employee("Akubah Asante", "EM-001", 6200.0),
            new HourlyEmployee("Cal Kind", "EM-H002", 125.0, 200),
            new CommissionEmployee("Yaa Badu", "EM-C065", 3000.0, 58000.0, 0.07),
            new Intern("Joe Hulk", "EM-IN006")
        };

        System.out.println("Staff Payroll");
        for(Employee e : staff){
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("%nEnd of Year Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\nStaff Details");
        for(Employee e : staff){
            System.out.println(Payroll.describe(e));
        }
    }


}
