import java.util.Scanner;

public class LatihanBelanjaBuah {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // main variable
        int jambu, semangka;
        double total, bayar, kembalian;
        double totalHargaJambu, totalHargaSemgngka;

        // Stock Buah
        int stockJambu, stockSemangka;
        stockJambu = 20;
        stockSemangka = 10;

        // Harga Buah
        double hargaJambu, hargaSemangka;
        hargaJambu = 3000;
        hargaSemangka = 5000;

        // Penyambutan
        System.out.println("Selamat datang di Toko Buah Lintang!!");
        System.out.println("========================================");

        // Stock buah
        System.out.println("Stock jambu sekarang: " + stockJambu);
        System.out.println("Stock semangka sekarang: " + stockSemangka);
        System.out.println();

        // Insert jumlah buah dari user
        System.out.println("Masukkan jumlah buah Jambu yang ingin ditambahkan :");

        jambu = input.nextInt();
        if (jambu > 20) {
            System.out.println("Permintaan anda terlalu banyak!");
            return;
        } else {
            System.out.println("Masukkan jumlah buah Semangka yang ingin ditambahkan :");
        }

        semangka = input.nextInt();
        if (semangka > 10) {
            System.out.println("Permintaan anda terlalu banyak!");
            return;
        } else {
            System.out.println();
        }

        // Insert Uang yang dibawa
        System.out.println("Masukan Uang yang kamu bawa: ");
        bayar = input.nextDouble();
        System.out.println();

        // Proses Kembalian
        totalHargaJambu = jambu * hargaJambu;
        totalHargaSemgngka = jambu * hargaSemangka;
        total = (jambu * hargaJambu) + (semangka * hargaSemangka);
        kembalian = bayar - total;

        // Output Kembalian
        System.out.println("Total Jambu yang anda beli: " + jambu + " (" + totalHargaJambu + ")");
        System.out.println("Total Semangka yang anda beli: " + semangka + " (" + totalHargaSemgngka + ")");
        System.out.println();
        System.out.println("Kembalian anda: " + kembalian);
        System.out.println();
        System.out.println("Terimakasih Telah Berbelanja!");
    }
}
