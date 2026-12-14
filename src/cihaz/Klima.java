package cihaz;

import hata.CihazKapaliException;

import hata.GecersizDegerException;
// sıra klimada
public class Klima extends Cihaz implements SicaklikAyarlanabilir {

    private int sicaklik;

    public Klima(String serino, String ad, String oda, int gucWatt) {
        super(serino, ad, oda, gucWatt);
        this.sicaklik = 24;
    }

    @Override
    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(
                    getSerino() + " " + getAd() + ": Kapalı olduğu için sıcaklık (" + derece + " C) ayarlanamaz."
            );
        }
        if (derece < 16 || derece > 30) {
            throw new GecersizDegerException(
                    getSerino() + " " + getAd() + ": " + derece + " derece gecersiz, aralık 16-30 olecek."
            );
        }
        this.sicaklik = derece;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }

    @Override
    public String toString() {
        return super.toString() + " | Sıcaklık: " + sicaklik + " C";
    }
}