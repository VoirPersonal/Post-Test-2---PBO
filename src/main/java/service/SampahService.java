package service;

import model.Sampah;
import model.Organik;
import model.Anorganik;
import java.util.ArrayList;

public class SampahService {
    public ArrayList<Sampah> dataSampah = new ArrayList<>();
    
    public void tambahOrganik(String jenis, double berat, String tingkatDekomposisi) {
        dataSampah.add(new Organik(jenis, berat, tingkatDekomposisi));
        System.out.println("Data sampah organik berhasil ditambahkan!");
    }
    
    public void tambahAnorganik(String jenis, double berat, boolean dapatDidaurUlang) {
        dataSampah.add(new Anorganik(jenis, berat, dapatDidaurUlang));
        System.out.println("Data sampah anorganik berhasil ditambahkan!");
    }
    
    public void lihatData() {
        if (dataSampah.isEmpty()) {
            System.out.println("Belum ada data sampah.");
            return;
        }
        
        System.out.println("\nDATA SAMPAH");
        System.out.println("==========================================");
        System.out.printf("%-5s %-20s %-10s %-15s %-20s%n", 
                         "No.", "Jenis", "Berat", "Kategori", "Info Tambahan");
        System.out.println("------------------------------------------");
        
        for (int i = 0; i < dataSampah.size(); i++) {
            Sampah s = dataSampah.get(i);
            String infoTambahan = "";
            
            if (s instanceof Organik) {
                infoTambahan = "Dekomposisi: " + ((Organik) s).tingkatDekomposisi;
            } else if (s instanceof Anorganik) {
                infoTambahan = "Daur Ulang: " + (((Anorganik) s).dapatDidaurUlang ? "Ya" : "Tidak");
            }
            
            System.out.printf("%-5d %-20s %-10.1f %-15s %-20s%n", 
                             i + 1, s.jenis, s.berat, s.kategori, infoTambahan);
        }
    }
    
    public void updateData(int index, String jenis, double berat) {
        if (index >= 0 && index < dataSampah.size()) {
            Sampah s = dataSampah.get(index);
            s.jenis = jenis;
            s.berat = berat;
            System.out.println("Data berhasil diupdate!");
        } else {
            System.out.println("Index tidak valid!");
        }
    }
    
    public void hapusData(int index) {
        if (index >= 0 && index < dataSampah.size()) {
            dataSampah.remove(index);
            System.out.println("Data berhasil dihapus!");
        } else {
            System.out.println("Index tidak valid!");
        }
    }
    
    // Fitur search sederhana
    public void cariData(String kataKunci) {
        if (dataSampah.isEmpty()) {
            System.out.println("Belum ada data sampah.");
            return;
        }
        
        ArrayList<Sampah> hasilPencarian = new ArrayList<>();
        
        for (Sampah s : dataSampah) {
            if (s.jenis.toLowerCase().contains(kataKunci.toLowerCase()) || 
                s.kategori.toLowerCase().contains(kataKunci.toLowerCase())) {
                hasilPencarian.add(s);
            }
        }
        
        if (hasilPencarian.isEmpty()) {
            System.out.println("Tidak ditemukan data dengan kata kunci '" + kataKunci + "'");
            return;
        }
        
        System.out.println("\nHASIL PENCARIAN: '" + kataKunci + "'");
        System.out.println("==========================================");
        System.out.printf("%-5s %-20s %-10s %-15s %-20s%n", 
                         "No.", "Jenis", "Berat", "Kategori", "Info Tambahan");
        System.out.println("------------------------------------------");
        
        for (int i = 0; i < hasilPencarian.size(); i++) {
            Sampah s = hasilPencarian.get(i);
            String infoTambahan = "";
            
            if (s instanceof Organik) {
                infoTambahan = "Dekomposisi: " + ((Organik) s).tingkatDekomposisi;
            } else if (s instanceof Anorganik) {
                infoTambahan = "Daur Ulang: " + (((Anorganik) s).dapatDidaurUlang ? "Ya" : "Tidak");
            }
            
            System.out.printf("%-5d %-20s %-10.1f %-15s %-20s%n", 
                             i + 1, s.jenis, s.berat, s.kategori, infoTambahan);
        }
    }
}