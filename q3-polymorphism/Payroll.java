//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q3 - Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff){
        double total = 0.0;
        for (Employee e : staff){
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e){
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent){
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e){
        if (e instanceof HourlyEmployee h){
            return h.getName() + "is an hourly worker." + "\n" + h.getName() + " worked " + h.getHoursWorked() + " hours";
        }else if (e instanceof CommissionEmployee c){
            return c.getName() + "is a commissioned worker." + "\n" + c.getName() + " made GHS " + c.getSalesTotal() + " in sales.";
        }
        return e.getName() + " is a on fixed salary.";
    }
}
