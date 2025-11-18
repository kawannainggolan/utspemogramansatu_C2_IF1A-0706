import java.util.Scanner;

public class FILE2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulang;
        
        do {
            System.out.println("\nMENU UTAMA");
            System.out.println("1. Hitung Pendapatan per Bulan");
            System.out.println("2. Hitung Pendapatan per Tahun");
            System.out.println("3. Lihat Total Potongan Setahun");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilih = input.nextInt();
            
            if (pilih == 1) {
                FILE1.hitungBulanan();
            }
            else if (pilih == 2) {
                if (FILE1.sudahHitung) {
                    double tahunan = FILE1.pendapatanBulanan * 12;
                    System.out.println("Pendapatan setahun: " + tahunan);
                    
                    if (tahunan < (FILE1.pendapatanBulanan)) {
                        System.out.println("PERINGATAN: Pendapatan tahunan kecil!");
                    }
                } else {
                    System.out.println("Data belum ada, hitung bulanan dulu!");
                }
            }
            else if (pilih == 3) {
                if (FILE1.sudahHitung) {
                    double potonganTahun = FILE1.potonganBulanan * 12;
                    System.out.println("Total potongan setahun: " + potonganTahun);
                } else {
                    System.out.println("Data belum ada, hitung bulanan dulu!");
                }
            }
            else if (pilih == 4) {
                System.out.println("Terima kasih!");
                break;
            }
            else {
                System.out.println("Pilihan tidak valid!");
            }
            
            System.out.print("\nUlang program? (ya/tidak): ");
            ulang = input.next();
            
        } while (ulang.equals("ya"));
        
        input.close();
    }
}