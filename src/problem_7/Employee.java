package problem_7;

abstract class Employee {
    String name;
    String id;

    public Employee(String n, String i) {
        name = n;
        id = i;
    }

    abstract double calculateMonthlySalary() throws InvalidSalaryException;

    public double printPaySlip() {
        try {
            double salary = calculateMonthlySalary();
            System.out.println(name + " | ID: " + id + " | Monthly Salary: $" + salary);
            return salary;
        } catch (InvalidSalaryException e) {
            System.out.println(name + " | ID: " + id + " | Error: " + e.getMessage());
            return 0;
        }
    }
}
