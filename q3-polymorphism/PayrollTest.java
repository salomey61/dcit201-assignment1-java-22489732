// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 3: Polymorphism (PayrollTest)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Mensah", "S001", 4000);
        staff[1] = new HourlyEmployee("Kofi Boateng", "S002", 20, 170);
        staff[2] = new CommissionEmployee("Esi Owusu", "S003", 2000, 10000, 0.05);
        staff[3] = new Intern("Yaw Darko", "S004");

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println();
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Default bonus (10%) for " + staff[0].getName() + ": GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus at 15% for " + staff[0].getName() + ": GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        System.out.println();
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}
