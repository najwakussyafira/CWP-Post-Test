package posttest2;  // Mendefinisikan package yang digunakan, yaitu posttest2

// Interface ini mendeklarasikan dua metode yang harus diimplementasikan oleh kelas yang mengimplementasikan interface ini
public interface Payable {
    
    // Metode ini digunakan untuk menghitung gaji karyawan
    // Mengambil objek Employee sebagai parameter dan mengembalikan nilai gaji dalam bentuk double
    double calculateSalary(Employee e);
    
    // Metode ini digunakan untuk menghitung gaji karyawan dengan bonus
    // Mengambil objek Employee dan faktor bonus (bonusFactor) sebagai parameter
    // Mengembalikan nilai gaji dengan bonus dalam bentuk double
    double calculateSalary(Employee e, double bonusFactor);
}
