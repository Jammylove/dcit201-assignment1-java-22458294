class Payroll {
    public void process(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            System.out.println(e);
            total += e.calculatePay();
        }
        System.out.printf("Total payroll: GHS %.2f%n", total);
    }
}