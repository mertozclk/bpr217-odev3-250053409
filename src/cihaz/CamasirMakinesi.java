package cihaz;
import hata.GecersizDegerException;
// CamasirMakinesi.java yı halledelim. Bu sınıf Cihaz sınıfından türetilmiş olacak ve zamanlayıcı özelliğine sahip olacak. Zamanlayıcı 1 ile 180 arasında olmalı, aksi takdirde GecersizDegerException fırlatılacak.
public class CamasirMakinesi extends Cihaz implements Zamanlanabilir {

    private int kalanDakika;

    public CamasirMakinesi(String serino, String ad, String oda, int gucWatt) {
        super(serino, ad, oda, gucWatt);
        this.kalanDakika = 0;
    }

    @Override
    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 180) {
            throw new GecersizDegerException(
                    getSerino() + " " + getAd() + ": " + dakika + " dakika geçersiz, aralık 1-180."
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
        return super.toString() + " | Zamanlayıcı: " + zamanlayiciDurumu();
    }
}