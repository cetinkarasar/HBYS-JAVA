package model;

public class HastaModel {
    private int id;        // ✅ int olmalı
    private String ad;
    private String soyad;
    private String tc;

    public HastaModel(int id, String ad, String soyad, String tc) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.tc = tc;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getTc() { return tc; }

    @Override
    public String toString() {
        return ad + " " + soyad + " (" + tc + ")";
    }
}
