package posttestbasic;  // Mendefinisikan package yang digunakan, yaitu posttestbasic

public class ScoreAnalyzer {  // Mendeklarasikan class ScoreAnalyzer yang digunakan untuk menganalisis nilai

    // Method untuk mengklasifikasikan hasil berdasarkan array nilai
    public String classifyResult(int[] scores) {
        // Cek jika array scores kosong atau null
        if (scores == null || scores.length == 0) {
            return "Poor";  // Jika array kosong atau null, hasilnya dianggap "Poor"
        }

        int n = scores.length;  // Menyimpan panjang array (jumlah nilai yang diberikan)
        int total = 0;  // Inisialisasi total nilai yang valid

        // Loop untuk menjumlahkan semua nilai yang valid (dalam rentang 0 hingga 100)
        for (int s : scores) {
            // hanya nilai 0..100 yang dihitung
            if (s >= 0 && s <= 100) {  // Memeriksa apakah nilai berada dalam rentang yang valid
                total += s;  // Menambahkan nilai ke total jika valid
            }
            // nilai di luar range dianggap 0 (tidak ditambah total)
        }

        // Menghitung rata-rata dari nilai yang valid
        double avg = (double) total / n;

        // Mengklasifikasikan hasil berdasarkan rata-rata
        if (avg >= 85) {
            return "Excellent";  // Jika rata-rata lebih besar atau sama dengan 85, hasilnya "Excellent"
        } else if (avg >= 70) {
            return "Good";  // Jika rata-rata lebih besar atau sama dengan 70, hasilnya "Good"
        } else if (avg >= 50) {
            return "Fair";  // Jika rata-rata lebih besar atau sama dengan 50, hasilnya "Fair"
        } else {
            return "Poor";  // Jika rata-rata kurang dari 50, hasilnya "Poor"
        }
    }
}
