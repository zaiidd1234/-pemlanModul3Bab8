public class Employee implements Payable {
    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    private Invoice[] invoices;

    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public int getRegistrationNumber() { return registrationNumber; }
    public String getName() { return name; }
    public int getSalaryPerMonth() { return salaryPerMonth; }
    public Invoice[] getInvoices() { return invoices; }

    public int getTotalShopping() {
        int total = 0;
        for (Invoice inv : invoices) {
            total += inv.getPayableAmount();
        }
        return total;
    }

    @Override
    public int getPayableAmount() {
        return salaryPerMonth - getTotalShopping();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(55)).append("\n");
        sb.append(String.format("  Karyawan  : %s (No. %d)%n", name, registrationNumber));
        sb.append(String.format("  Gaji Pokok: Rp%,d%n", salaryPerMonth));
        sb.append("-".repeat(55)).append("\n");
        sb.append("  Detail Belanja Koperasi:\n");

        for (Payable p : invoices) {
            sb.append(p.toString()).append("\n");
        }

        sb.append("-".repeat(55)).append("\n");
        sb.append(String.format("  Total Belanja   : Rp%,d%n", getTotalShopping()));
        sb.append(String.format("  Gaji Diterima   : Rp%,d%n", getPayableAmount()));
        sb.append("=".repeat(55));
        return sb.toString();
    }
}