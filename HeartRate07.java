import java.util.Scanner;

public class HeartRate07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int usia;
        double hr;

        System.out.print("Masukkan usia: ");
        usia = sc.nextInt();
        System.out.print("Masukkan HR (Heart Rate): ");
        hr = sc.nextDouble();

        if (usia < 10 || usia > 100) {
            System.out.println("Usia tidak masuk akal. Harus diantara 10 dan 100 tahun.");
            return;
        } else if (hr <= 0) {
            System.out.println("HR tidak masuk akal. Harus lebih dari 0.");
            return;
        }
        

        double mhr = 220 - usia;
        double persentaseMHR = hr/mhr * 100;
        long persenMHRdibulatkan = Math.round(persentaseMHR);

        String kategori;
        String saran;

        if (persentaseMHR < 50) {
            kategori = "Sangat ringan";
            saran = "Pemanasan, manfaat minimal.";
        } else if (persentaseMHR < 60) {
            kategori = "Ringan";
            saran = "Peningkatan dasar kebugaran.";
        } else if (persentaseMHR < 70) {
            kategori = "Sedang";
            saran = "Zona aerobik nyaman.";
        } else if (persentaseMHR <= 85) {
            kategori = "Kuat";
            saran = "Meningkatkan kapasitas kardiorespirasi.";
        } else {
            kategori = "Sangat berat";
            saran = "Berisiko bagi pemula, batasi durasi.";
        }

        // Tampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Usia: " + usia + " tahun");
        System.out.println("MHR (Maksimum): " + mhr + " denyut/menit");
        System.out.println("%MHR: " + persenMHRdibulatkan + "%");
        System.out.println("Kategori: " + kategori);
        System.out.println("Saran: " + saran);

        sc.close();
    }
}
