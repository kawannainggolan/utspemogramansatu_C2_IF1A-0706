import java.util.Scanner;

public class FILE1 {
    static double pendapatanBulanan = 0;
    static double potonganBulanan = 0;
    static boolean sudahHitung = false;
    
    public static void hitungBulanan() {
        Scanner input = new Scanner(System.in);
        
        System.out.println("HITUNG PENDAPATAN BULANAN");
        
        System.out.print("Jumlah proyek: ");
        int proyek = input.nextInt();
        
        System.out.print("Tarif per proyek: ");
        double tarif = input.nextDouble();
        
        System.out.print("Bonus revisi: ");
        double bonus = input.nextDouble();
        
        System.out.print("Biaya aplikasi: ");
        double aplikasi = input.nextDouble();
        
        System.out.print("Biaya internet: ");
        double internet = input.nextDouble();
        
        // Hitung
        double kotor = proyek * tarif;
        double potongan = kotor * 0.12;
        double sisa = kotor - potongan;
        double biaya = aplikasi + internet;
        double bersih = sisa - biaya + bonus;
        
        // Cek peringatan
        if (bersih < biaya) {
            System.out.println("PERINGATAN: Pendapatan kecil dari biaya!");
        }
        
        // Simpan data
        pendapatanBulanan = bersih;
        potonganBulanan = potongan;
        sudahHitung = true;
        
        // Hasil
        System.out.println("Hasil:");
        System.out.println("Pendapatan kotor: " + kotor);
        System.out.println("Potongan platform: " + potongan);
        System.out.println("Biaya operasional: " + biaya);
        System.out.println("Bonus: " + bonus);
        System.out.println("Pendapatan bersih: " + bersih);
    }
}