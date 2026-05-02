public class MainInterface {
    public static void main(String[] args) {
 
        Invoice[] invoicesZaidan = {
            new Invoice("Beras 5kg",      2, 65000),
            new Invoice("Minyak Goreng",  3, 20000),
            new Invoice("Sabun Mandi",    5, 8000)
        };
        Employee zaidan = new Employee(1001, "Zaidan", 5000000, invoicesZaidan);

        Invoice[] invoicesNaadzifah = {
            new Invoice("Gula Pasir 1kg", 4, 14000),
            new Invoice("Kopi Sachet",   10, 3000),
            new Invoice("Detergen",       2, 25000)
        };
        Employee naadzifah = new Employee(1002, "Naadzifah", 4500000, invoicesNaadzifah);

        Payable[] payables = { zaidan, naadzifah };
 
        System.out.println("\n  NV. MENEER — LAPORAN PENGGAJIAN BULANAN\n");
 
        for (Payable p : payables) {
            System.out.println(p.toString()); 
            System.out.printf("  >> Jumlah yang harus dibayar: Rp%,d%n%n",
                    p.getPayableAmount());
        }
    }
}