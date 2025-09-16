package model;

public class Organik extends Sampah {
    public String tingkatDekomposisi;
    
    public Organik(String jenis, double berat, String tingkatDekomposisi) {
        super(jenis, berat, "Organik");
        this.tingkatDekomposisi = tingkatDekomposisi;
    }
}