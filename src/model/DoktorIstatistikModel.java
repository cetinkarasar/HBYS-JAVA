package model;

public class DoktorIstatistikModel {
    private String ad;
    private String soyad;
    private int receteSayisi;

    public DoktorIstatistikModel(String ad, String soyad, int receteSayisi){
        this.ad = ad;
        this.soyad = soyad;
        this.receteSayisi = receteSayisi;

    }

    //Getterler
    public String getAd(){
        return ad;
    }
    public String getSoyad(){
        return soyad;
    }

    public int getReceteSayisi(){
        return receteSayisi;
    }
}
