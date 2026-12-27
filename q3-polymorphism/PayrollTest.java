// Name: Khadijatu Joanita Alhassan | Student ID: 22450799 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kojo Mensah", "ST001", 5000),
            new HourlyEmployee("Akosua Boateng", "ST002", 30, 170),
            new CommissionEmployee("Yaw Asare", "ST003", 2000, 10000, 0.05),
            new Intern("Joanita Alhassan", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for first employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for first employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));
    }
}
