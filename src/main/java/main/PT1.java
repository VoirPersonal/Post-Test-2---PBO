package main;

import service.SampahService;
import java.util.Scanner;

public class PT1 {
    private static SampahService service = new SampahService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== BANK SAMPAH ===");
            System.out.println("1. Tambah Data Sampah");
            System.out.println("2. Lihat Data Sampah");
            System.out.println("3. Update Data Sampah");
            System.out.println("4. Hapus Data Sampah");
            System.out.println("5. Cari Data Sampah");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu (1-6): ");
            
            String input = scanner.nextLine();
            
            // Validasi input menu
            if (!isAngkaValid(input, 1, 6)) {
                System.out.println("Input tidak valid! Harus angka antara 1-6.");
                continue;
            }
            
            int pilihan = Integer.parseInt(input);
            
            switch (pilihan) {
                case 1:
                    tambahSampah();
                    break;
                case 2:
                    service.lihatData();
                    break;
                case 3:
                    updateData();
                    break;
                case 4:
                    hapusData();
                    break;
                case 5:
                    cariData();
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan Bank Sampah!");
                    return;
            }
        }
    }
    
    private static void tambahSampah() {
        System.out.println("\n=== TAMBAH DATA SAMPAH ===");
        System.out.println("Pilih jenis sampah:");
        System.out.println("1. Sampah Organik");
        System.out.println("2. Sampah Anorganik");
        System.out.print("Pilihan (1-2): ");
        
        String inputJenis = scanner.nextLine();
        
        // Validasi input jenis sampah
        if (!isAngkaValid(inputJenis, 1, 2)) {
            System.out.println("Pilihan harus 1 atau 2!");
            return;
        }
        
        int jenisSampah = Integer.parseInt(inputJenis);
        
        System.out.print("Masukkan jenis sampah: ");
        String jenis = scanner.nextLine();
        
        // Validasi input tidak kosong
        if (jenis.trim().isEmpty()) {
            System.out.println("Jenis sampah tidak boleh kosong!");
            return;
        }
        
        System.out.print("Masukkan berat sampah (kg): ");
        String inputBerat = scanner.nextLine();
        
        // Validasi input berat
        if (!isAngkaDecimalValid(inputBerat)) {
            System.out.println("Berat harus berupa angka positif!");
            return;
        }
        
        double berat = Double.parseDouble(inputBerat);
        
        if (jenisSampah == 1) {
            // Sampah Organik
            System.out.print("Masukkan tingkat dekomposisi (Cepat/Sedang/Lambat): ");
            String dekomposisi = scanner.nextLine();
            
            // Validasi input dekomposisi
            if (!dekomposisi.equalsIgnoreCase("Cepat") && 
                !dekomposisi.equalsIgnoreCase("Sedang") && 
                !dekomposisi.equalsIgnoreCase("Lambat")) {
                System.out.println("Tingkat dekomposisi harus Cepat, Sedang, atau Lambat!");
                return;
            }
            
            service.tambahOrganik(jenis, berat, dekomposisi);
        } else {
            // Sampah Anorganik
            System.out.print("Apakah sampah dapat didaur ulang? (y/n): ");
            String pilihan = scanner.nextLine();
            
            // Validasi input pilihan
            if (!pilihan.equalsIgnoreCase("y") && !pilihan.equalsIgnoreCase("n")) {
                System.out.println("Pilihan harus y atau n!");
                return;
            }
            
            boolean daurUlang = pilihan.equalsIgnoreCase("y");
            
            service.tambahAnorganik(jenis, berat, daurUlang);
        }
    }
    
    private static void updateData() {
        service.lihatData();
        if (service.dataSampah.isEmpty()) return;
        
        System.out.print("Pilih nomor data yang akan diupdate: ");
        String inputIndex = scanner.nextLine();
        
        // Validasi input index
        if (!isAngkaValid(inputIndex, 1, service.dataSampah.size())) {
            System.out.println("Nomor data tidak valid!");
            return;
        }
        
        int index = Integer.parseInt(inputIndex) - 1;
        
        System.out.print("Masukkan jenis baru: ");
        String jenis = scanner.nextLine();
        
        // Validasi input tidak kosong
        if (jenis.trim().isEmpty()) {
            System.out.println("Jenis sampah tidak boleh kosong!");
            return;
        }
        
        System.out.print("Masukkan berat baru (kg): ");
        String inputBerat = scanner.nextLine();
        
        // Validasi input berat
        if (!isAngkaDecimalValid(inputBerat)) {
            System.out.println("Berat harus berupa angka positif!");
            return;
        }
        
        double berat = Double.parseDouble(inputBerat);
        
        service.updateData(index, jenis, berat);
    }
    
    private static void hapusData() {
        service.lihatData();
        if (service.dataSampah.isEmpty()) return;
        
        System.out.print("Pilih nomor data yang akan dihapus: ");
        String inputIndex = scanner.nextLine();
        
        // Validasi input index
        if (!isAngkaValid(inputIndex, 1, service.dataSampah.size())) {
            System.out.println("Nomor data tidak valid!");
            return;
        }
        
        int index = Integer.parseInt(inputIndex) - 1;
        
        System.out.print("Yakin ingin menghapus? (y/n): ");
        String konfirmasi = scanner.nextLine();
        
        // Validasi input konfirmasi
        if (!konfirmasi.equalsIgnoreCase("y") && !konfirmasi.equalsIgnoreCase("n")) {
            System.out.println("Pilihan harus y atau n!");
            return;
        }
        
        if (konfirmasi.equalsIgnoreCase("y")) {
            service.hapusData(index);
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }
    
    private static void cariData() {
        System.out.print("Masukkan kata kunci pencarian: ");
        String kataKunci = scanner.nextLine();
        
        // Validasi input tidak kosong
        if (kataKunci.trim().isEmpty()) {
            System.out.println("Kata kunci tidak boleh kosong!");
            return;
        }
        
        service.cariData(kataKunci);
    }
    
    // Method untuk validasi angka
    private static boolean isAngkaValid(String input, int min, int max) {
        try {
            int angka = Integer.parseInt(input);
            return angka >= min && angka <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // Method untuk validasi angka decimal
    private static boolean isAngkaDecimalValid(String input) {
        try {
            double angka = Double.parseDouble(input);
            return angka > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}