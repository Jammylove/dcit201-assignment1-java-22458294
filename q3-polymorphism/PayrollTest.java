public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new HourlyEmployee("Ama Serwaa Akoto", "E001", 50, 160),
            new CommissionEmployee("Kojo Yaw Mensah", "E002", 5000, 20000, 0.05),
            new InternEmployee("Efua Ella Boateng", "E003")
        };

        Payroll payroll = new Payroll();
        payroll.process(staff);
    }
}