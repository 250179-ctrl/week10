package problem_7;

class CommissionEmployee extends Employee {
    double baseSalary;
    double salesAmount;
    double commissionRate;

    public CommissionEmployee(String n, String i, double base, double sales, double rate) {
        super(n, i);
        baseSalary = base;
        salesAmount = sales;
        commissionRate = rate;
    }

    double calculateMonthlySalary() throws InvalidSalaryException {
        if (commissionRate < 0 || commissionRate > 1)
            throw new InvalidSalaryException("Commission rate must be between 0 and 1");
        return baseSalary + (salesAmount * commissionRate);
    }
}
