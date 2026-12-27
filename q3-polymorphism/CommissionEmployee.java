class CommissionEmployee extends Employee {
    private double totalSales;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double monthlySalary, double totalSales, double commissionRate) {
        super(name, staffId, monthlySalary);
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (totalSales * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}