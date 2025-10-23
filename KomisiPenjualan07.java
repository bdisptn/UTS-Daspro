import java.util.Scanner;

public class KomisiPenjualan07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int omzet, rating;
        String sertif;

        System.out.print("Masukkan omzet bulanan(Rp): ");
        omzet = sc.nextInt();
        System.out.print("Masukkan rating kinerja (1 - 100): ");
        rating = sc.nextInt();
        System.out.print("Apakah memiliki sertifikasi professional (Ya/Tidak): ");
        sertif = sc.next().toLowerCase();

        double persenKomisi = 0.0;
        double bonusSertifikasi = 0.0;

        if (rating < 70) {
            persenKomisi = 0.0;
            System.out.println("\nRating di bawah 70, tidak memenuhi syarat komisi.");
        } else {
            if (omzet < 50_000_000) {
                persenKomisi = 0.01;
            } else if (omzet < 100_000_000) {
                persenKomisi = 0.02;
            } else {
                persenKomisi = 0.03;
            }

            if (rating >= 90) {
                persenKomisi += 0.01;
            }

            if (sertif.equals("ya")) {
                bonusSertifikasi = 500_000;
            }
        }

        double jumlahKomisi = omzet * persenKomisi;
        double total = jumlahKomisi + bonusSertifikasi;

        // --- Tampilkan Hasil ---
        System.out.println("\n=== RINCIAN PERHITUNGAN KOMISI ===");
        System.out.println("Omzet\t\t\t: Rp " + String.format("%,.0f", omzet));
        System.out.println("Rating\t\t\t: " + rating);
        System.out.println("Sertifikasi\t\t: " + sertif);
        System.out.println("Persentase Komisi\t: " + (int) (persenKomisi * 100) + " %");
        System.out.println("Jumlah Komisi\t\t: Rp " + String.format("%,.0f", jumlahKomisi));
        System.out.println("Bonus Sertifikasi\t: Rp " + String.format("%,.0f", bonusSertifikasi));
        System.out.println("------------------------------------");
        System.out.println("Total Komisi Akhir\t: Rp " + String.format("%,.0f", total));

        sc.close();
    }
}
