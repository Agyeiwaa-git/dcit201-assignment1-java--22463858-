//LUKEISHIA OSEI AGYEIWAA,22463858,Q3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return "Hourly employee worked " +
                    hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return "Commission employee made sales of GHS " +
                    commission.getSalesTotal() + ".";

        } else if (e instanceof Intern) {
            return "Intern receives a fixed stipend of GHS 1200.";

        } else {
            return "Salaried employee receives a fixed monthly salary.";
        }
    }
}

