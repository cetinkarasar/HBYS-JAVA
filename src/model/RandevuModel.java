package model;

public class RandevuModel {
    private int id;
    private String hasta;
    private String doktor;
    private String tarih;
    private String saat;

    public RandevuModel(int id, String hasta, String doktor, String tarih, String saat) {
        this.id = id;
        this.hasta = hasta;
        this.doktor = doktor;
        this.tarih = tarih;
        this.saat = saat;
    }

    public int getId() { return id; }
    public String getHasta() { return hasta; }
    public String getDoktor() { return doktor; }
    public String getTarih() { return tarih; }
    public String getSaat() { return saat; }
}
