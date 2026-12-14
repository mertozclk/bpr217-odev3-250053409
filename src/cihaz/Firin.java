package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Firin extends Cihaz implements SicaklikAyarlanabilir, Zamanlanabilir {

    private int sicaklik;
    private int kalanDakika;

    public Firin(String serino, String ad, String oda, int gucWatt) {
        super(serino, ad, oda, gucWatt);
        this.sicaklik = 180;
        this.kalanDakika = 0;
    }

    @Override
    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(
                    getSerino() + " " + getAd() + ": Kapalı olduğu için Sıcaklık (" + derece + " C) ayarlanamaz."
            );
        }
        if (derece < 50 || derece > 250) {
            throw new GecersizDegerException(
                    getSerino() + " " + getAd() + ": " + derece + " derece geçersiz, aralık 50-250 arasında olmalıu."
            );
        }
        this.sicaklik = derece;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }

    @Override
    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 120) {
            throw new GecersizDegerException(
                    getSerino() + " " + getAd() + ": " + dakika + " dakika geçersiz, aralık 1-120 arasında olmalı."
            );
        }
        this.kalanDakika = dakika;
    }

    @Override
    public int getKalanDakika() {
        return kalanDakika;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Sıcaklık: " + sicaklik + " C"
                + " | Zamanlayıcı: " + zamanlayiciDurumu();
    }
}