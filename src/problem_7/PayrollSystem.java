package problem_7;

public class PayrollSystem {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee("Alice", "FT01", 60000),
                new PartTimeEmployee("Bob", "PT01", 20, 100),
                new CommissionEmployee("Charlie", "CM01", 2000, 5000, 0.1),
                new FullTimeEmployee("David", "FT02", -50000),  // invalid
                new CommissionEmployee("Eve", "CM02", 1500, 3000, 1.2) // invalid
        };

        double totalSalary = 0;

        for (Employee e : employees) {
            totalSalary += e.printPaySlip();
        }

        System.out.println("Total valid salary paid: $" + totalSalary);
    }
}
