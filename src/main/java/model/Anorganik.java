package model;

public class Anorganik extends Sampah {
    public boolean dapatDidaurUlang;
    
    public Anorganik(String jenis, double berat, boolean dapatDidaurUlang) {
        super(jenis, berat, "Anorganik");
        this.dapatDidaurUlang = dapatDidaurUlang;
    }
}