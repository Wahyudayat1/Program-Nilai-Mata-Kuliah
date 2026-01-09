package soaluts;

public class HasilHitung {
    public String grade;
    
    // Pastikan namanya "hitungNilai" agar sama dengan yang dipanggil tombol
    public void hitungNilai(double absen, int pertemuan, double tugas, double uts, double uas) {
        double nilaiAbsen = (absen / pertemuan) * 10;
        double totalNilai = nilaiAbsen + (tugas * 0.2) + (uts * 0.3) + (uas * 0.4);

        if (totalNilai >= 80) grade = "A";
        else if (totalNilai >= 70) grade = "B";
        else if (totalNilai >= 60) grade = "C";
        else if (totalNilai >= 50) grade = "D";
        else grade = "E";
    }
}