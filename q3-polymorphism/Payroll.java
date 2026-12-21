// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 3: Polymorphism (Payroll)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    // Overloaded: default 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Overloaded: custom percent
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
