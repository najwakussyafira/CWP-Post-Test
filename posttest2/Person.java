package posttest2;  // Mendefinisikan package yang digunakan, yaitu posttest2

public class Person {  // Mendeklarasikan class Person yang akan menyimpan data pribadi
    private String id;  // Variabel id untuk menyimpan ID orang (private, hanya bisa diakses di dalam class)
    private String name;  // Variabel name untuk menyimpan nama orang (private)
    private String gender;  // Variabel gender untuk menyimpan jenis kelamin orang (private)
    private int age;  // Variabel age untuk menyimpan usia orang (private)

    // Konstruktor yang digunakan untuk menginisialisasi objek Person dengan parameter id, name, gender, dan age
    public Person(String id, String name, String gender, int age) {
        this.id = id;  // Menginisialisasi id dengan nilai yang diterima dari konstruktor
        this.name = name;  // Menginisialisasi name dengan nilai yang diterima dari konstruktor
        this.gender = gender;  // Menginisialisasi gender dengan nilai yang diterima dari konstruktor
        this.age = age;  // Menginisialisasi age dengan nilai yang diterima dari konstruktor
    }

    // Getter untuk id, mengembalikan nilai id yang disimpan dalam objek
    public String getId() {
        return id;
    }

    // Getter untuk name, mengembalikan nilai name yang disimpan dalam objek
    public String getName() {
        return name;
    }

    // Getter untuk gender, mengembalikan nilai gender yang disimpan dalam objek
    public String getGender() {
        return gender;
    }

    // Getter untuk age, mengembalikan nilai age yang disimpan dalam objek
    public int getAge() {
        return age;
    }

    // Method getInfo yang mengembalikan informasi lengkap tentang person dalam format: "Name (Gender, Age)"
    public String getInfo() {
        return name + " (" + gender + ", " + age + ")";  // Menggabungkan nama, gender, dan age dalam satu string
    }
}
