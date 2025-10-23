import java.util.Scanner;

public class BilanganTerkecil07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int angka1, angka2, angka3, terkecil = 0;

        System.out.print("Masukkan angka ke-1: ");
        angka1 = sc.nextInt();
        System.out.print("Masukkan angka ke-2: ");
        angka2 = sc.nextInt();
        System.out.print("Masukkan angka ke-3: ");
        angka3 = sc.nextInt();

        if (angka1 <= angka2 && angka1 <= angka3) {
            terkecil = angka1;
        } else if (angka2 <= angka1 && angka2 <= angka3) {
            terkecil = angka2;
        } else if (angka3 <= angka1 && angka3 <= angka2) {
            terkecil = angka3;
        } 

        if (angka1 == angka2 && angka1 == angka3) {
            System.out.println("Ketiga angka sama dan merupakan angka terkecil: " + angka1);
        } else if (angka1 == angka2 && angka1 == terkecil) {
            System.out.println("Ada dua angka terkecil yang sama: " + angka1 + " dan " + angka2);
        } else if (angka1 == angka3 && angka1 == terkecil) {
            System.out.println("Ada dua angka terkecil yang sama: " + angka1 + " dan " + angka3);
        } else if (angka2 == angka3 && angka2 == terkecil) {
            System.out.println("Ada dua angka terkecil yang sama: " + angka2 + " dan " + angka3);
        } else {
            System.out.println("Angka terkecil adalah " + terkecil);
        }

        sc.close();
    }

}
