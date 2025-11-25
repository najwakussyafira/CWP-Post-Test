package posttest2;  // Mendefinisikan package yang digunakan, yaitu posttest2

public class Accounting extends Employee implements Payable {  // Accounting adalah subclass dari Employee dan mengimplementasikan interface Payable

    // sesuai test: special ID = "A001"
    private static final String SPECIAL_ID = "A001";  // ID khusus untuk Accounting, yang hanya bisa menghitung gaji
    private static final double baseSalaryStaff = 5000.0;  // Gaji pokok untuk karyawan dengan role "Staff"
    private static final double baseSalaryManager = 7000.0;  // Gaji pokok untuk karyawan dengan role "Manager"

    // Konstruktor untuk inisialisasi objek Accounting
    public Accounting(String id, String name, String gender, int age) {
        // Memanggil konstruktor dari class Employee untuk menginisialisasi id, name, gender, age, dan role ("Accounting")
        super(id, name, gender, age, "Accounting");
    }

    // Method bantu untuk menghitung gaji dasar sesuai dengan role dan ID
    private double coreSalary(Employee e) {
        // hanya Accounting dengan id SPECIAL_ID yang boleh menghitung gaji
        if (!getId().equals(SPECIAL_ID)) {  // Jika id bukan "A001", tidak boleh menghitung gaji
            return 0.0;
        }

        String r = e.getRole();  // Mendapatkan role dari objek Employee
        if (r == null) return 0.0;  // Jika role tidak ada, kembalikan gaji 0

        // Cek role karyawan dan hitung gaji sesuai dengan role
        if (r.equalsIgnoreCase("Staff")) {
            return baseSalaryStaff;  // Jika role "Staff", kembalikan gaji staff
        } else if (r.equalsIgnoreCase("Manager")) {
            return baseSalaryManager;  // Jika role "Manager", kembalikan gaji manager
        } else {
            return 0.0;  // Jika role tidak sesuai, kembalikan gaji 0
        }
    }

    // Implementasi metode dari interface Payable
    @Override
    public double calculateSalary(Employee e) {
        return coreSalary(e);  // Menghitung gaji dasar
    }

    // Implementasi metode dari interface Payable dengan bonus
    @Override
    public double calculateSalary(Employee e, double bonusFactor) {
        double base = coreSalary(e);  // Menghitung gaji dasar
        if (base == 0.0) {  // Jika gaji dasar 0, berarti akses ditolak
            return 0.0;
        }
        return base + base * bonusFactor;  // Menghitung gaji dengan bonus
    }

    // Method untuk mendapatkan informasi tentang Accounting
    // Meski tidak dipakai di test, method ini mengikuti struktur UML
    public String getAccountingInfo() {
        return getEmployeeInfo();  // Mengembalikan informasi lengkap tentang employee (termasuk role)
    }

    // Override method getEmployeeInfo untuk menambahkan teks sesuai yang diharapkan oleh test
    @Override
    public String getEmployeeInfo() {
        return super.getEmployeeInfo()  // Memanggil getEmployeeInfo() dari class Employee
                + " | Can calculate salaries for Staff & Manager";  // Menambahkan informasi tambahan
    }
}
