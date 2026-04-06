import java.util.Scanner;

public class latihan4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan SKS: ");
        int sks = input.nextInt();

        int realisasi;

        if (sks == 2) {
            realisasi = 14;
        } else if (sks == 3) {
            realisasi = 21;
        } else {
            System.out.println("SKS tidak valid!");
            return;
        }

        System.out.print("Masukkan Kehadiran: ");
        int hadir = input.nextInt();

        System.out.print("Nilai Tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS: ");
        double uas = input.nextDouble();

        double total = ((double) hadir / realisasi) * 10
                     + (tugas / 100) * 20
                     + (uts / 100) * 30
                     + (uas / 100) * 40;

        System.out.println("Total Nilai: " + total);
    }
}