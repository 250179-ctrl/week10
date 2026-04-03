package problem_7;

class FullTimeEmployee extends Employee {
    double annualSalary;

    public FullTimeEmployee(String n, String i, double salary) {
        super(n, i);
        annualSalary = salary;
    }

    double calculateMonthlySalary() throws InvalidSalaryException {
        if (annualSalary <= 0) throw new InvalidSalaryException("Annual salary must be > 0");
        return annualSalary / 12;
    }
}
