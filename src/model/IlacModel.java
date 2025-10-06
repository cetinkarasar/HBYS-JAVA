package model;

public class IlacModel {
    private int id;
    private String ad;
    private String etken_madde;
    private String firma;

    public IlacModel(int id, String ad, String etken_madde, String firma){
        this.id = id;
        this.ad = ad;
        this.etken_madde = etken_madde;
        this.firma = firma;
    }
    public int getId(){return id;}
    public String getAd(){return ad;}
    public String getEtken_madde(){return etken_madde;}
    public String getFirma(){return firma;}

    @Override
    public String toString(){
        return ad + " (" + firma + ")";

    }
}
