package problem_7;

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    public PartTimeEmployee(String n, String i, double rate, int hours) {
        super(n, i);
        hourlyRate = rate;
        hoursWorked = hours;
    }

    double calculateMonthlySalary() throws InvalidSalaryException {
        if (hourlyRate <= 0 || hoursWorked < 0)
            throw new InvalidSalaryException("Invalid hourly rate or hours worked");
        return hourlyRate * hoursWorked;
    }
}