package model;

public class DoktorModel {
    private int id;        // ✅ int olmalı
    private String ad;
    private String soyad;
    private String brans;

    public DoktorModel(int id, String ad, String soyad, String brans) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.brans = brans;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getBrans() { return brans; }

    @Override
    public String toString() {
        return ad + " " + soyad + " (" + brans + ")";
    }
}
