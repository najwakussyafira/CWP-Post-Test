package posttest2;  // Mendefinisikan package yang digunakan, yaitu posttest2

public class Employee extends Person {  // Employee adalah subclass dari Person, jadi mewarisi semua atribut dan metode Person
    // hint di test: role sebaiknya protected agar dapat diakses oleh subclass lain
    protected String role;  // Variabel role untuk menyimpan jabatan (role) seorang karyawan

    // Konstruktor untuk menginisialisasi objek Employee dengan id, name, gender, age, dan role
    public Employee(String id, String name, String gender, int age, String role) {
        super(id, name, gender, age);  // Memanggil konstruktor dari class Person untuk menginisialisasi id, name, gender, age
        this.role = role;  // Menginisialisasi role sesuai dengan parameter yang diterima
    }

    // Getter untuk role, mengembalikan nilai role yang disimpan dalam objek Employee
    public String getRole() {
        return role;
    }

    // Method getEmployeeInfo yang mengembalikan informasi lengkap tentang karyawan (nama, gender, age, dan role)
    // Expected output di test: "Budi (Male, 25) | Role: Staff"
    public String getEmployeeInfo() {
        return getInfo() + " | Role: " + role;  // Memanggil method getInfo() dari class Person untuk mendapatkan nama, gender, age
                                             // Lalu menambahkan informasi role
    }
}
