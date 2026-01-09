package soaluts;

public class SoalUTS {
    public static void main(String[] args) {
        // Baris ini sangat penting untuk memanggil Form yang Anda desain
        Hitung frameUtama = new Hitung(); 
        
        // Memunculkan jendela aplikasi
        frameUtama.setVisible(true); 
        
        // Membuat jendela muncul di tengah layar
        frameUtama.setLocationRelativeTo(null); 
    }
}