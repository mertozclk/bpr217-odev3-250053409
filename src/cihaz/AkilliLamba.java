// AkilliLamba.java yı halledelim. Bu sınıf Cihaz sınıfından türetilmiş olacak ve parlaklık özelliğine sahip olacak. Parlaklık 0 ile 100 arasında olmalı, aksi takdirde GecersizDegerException fırlatılacak.
package cihaz;

import hata.GecersizDegerException;

public class AkilliLamba extends Cihaz {

    private int parlaklik;

    public AkilliLamba(String serino, String ad, String oda, int gucWatt, int parlaklik) {
        super(serino, ad, oda, gucWatt);
        setParlaklik(parlaklik);
    }

    public AkilliLamba(String serino, String ad, int gucWatt, int parlaklik) {
        super(serino, ad, gucWatt);
        setParlaklik(parlaklik);
    }

    public int getParlaklik() {
        return parlaklik;
    }

    public void setParlaklik(int parlaklik) {
        if (parlaklik < 0 || parlaklik > 100) {
            throw new GecersizDegerException(
                    getSerino() + " " + getAd() + ": " + parlaklik + " geçersiz parlaklık, aralık 0-100 olacak."
            );
        }
        this.parlaklik = parlaklik;
    }

    @Override
    public String toString() {
        return super.toString() + " | Parlaklık: %" + parlaklik;
    }
}