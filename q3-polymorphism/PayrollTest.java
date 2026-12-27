//LUKEISHIA OSEI AGYEIWAA,22463858,Q3

public class PayrollTest {
  
public static void main(String[] args) {

        // Create employees
        Employee emp1 = new Employee("Luke", "EMP001", 3000.00);

        Employee emp2 = new HourlyEmployee("Agyeiwaa", "EMP002", 20.00, 180);

        Employee emp3 = new CommissionEmployee(
                "David", "EMP003", 2000.00, 10000.00, 0.05);

        Employee emp4 = new Intern("Eugenia", "EMP004");

        // Store employees in an array
        Employee[] staff = {emp1, emp2, emp3, emp4};

        // Display employee details
        System.out.println("========== EMPLOYEE DETAILS ==========");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Calculate total payroll
        System.out.println("\n========== TOTAL PAYROLL ==========");
        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Calculate bonuses
        System.out.println("\n========== EMPLOYEE BONUSES ==========");

        for (Employee employee : staff) {
            System.out.printf("%s Bonus (10%%): GHS %.2f%n",
                    employee.getName(),
                    Payroll.calculateBonus(employee));

            System.out.printf("%s Bonus (20%%): GHS %.2f%n",
                    employee.getName(),
                    Payroll.calculateBonus(employee, 0.20));
        }

        // Describe employee types
        System.out.println("\n========== EMPLOYEE DESCRIPTIONS ==========");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
