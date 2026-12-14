package cihaz;

import hata.AsiriYukException;
import java.util.Arrays;
//ev yöneticisi sınıfımızı yazalım cihazları yöneticek cihazları açıp kapatacak ve toplam güç kontrolü yapacak
//yaz artık bişeyler
public class EvYoneticisi {

    private final Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        this.cihazlar = new Cihaz[20];
        this.cihazSayisi = 0;
    }
    //cihaz ekleme metodunu yazalım cihaz sayısı 20yi geçemez ve aynı seri numarasına sahip cihaz eklenemez
    public void cihazEkle(Cihaz cihaz) {
        if (cihaz == null) {
            throw new IllegalArgumentException("Eklenecek cihaz null olamaz.");
        }
        if (cihazSayisi >= cihazlar.length) {
            throw new IllegalArgumentException(
                    cihaz.getSerino() + " " + cihaz.getAd() + ": Cihaz kapasitesi (" + cihazlar.length + ") dolu."
            );
        }
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].equals(cihaz)) {
                throw new IllegalArgumentException(
                        cihaz.getSerino() + " " + cihaz.getAd() + ": Bu seri numarasina sahip cihaz zaten mevcut."
                );
            }
        }
        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }
    //açık cihazların toplam gücünü hesaplayan bir metod yazalım
    public int acikCihazlarinToplamGucu() {
        int toplamGuc = 0;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].acikMi()) {
                toplamGuc += cihazlar[indeks].getGucWatt();
            }
        }
        return toplamGuc;
    }
    //cihaz açma metodunu yazlaım
    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz bulunanCihaz = null;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].getSerino().equals(seriNo)) {
                bulunanCihaz = cihazlar[indeks];
                break;
            }
        }

        if (bulunanCihaz == null) {
            throw new IllegalArgumentException("Seri numarası " + seriNo + " olan cihaz bulunamadı.");
        }

        if (bulunanCihaz.acikMi()) {
            return;
        }

        int yeniToplamGuc = acikCihazlarinToplamGucu() + bulunanCihaz.getGucWatt();
        if (yeniToplamGuc > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(
                    bulunanCihaz.getSerino() + " " + bulunanCihaz.getAd()
                            + ": Açılırsa toplam güç " + yeniToplamGuc + " W olacak, azami sınır"
                            + Cihaz.AZAMI_TOPLAM_GUC + " W."
            );
        }

        bulunanCihaz.ac();
    }
    // cihazların güçlerine göre sıralayıp yazdıran bir metod yazalım
    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);
        for (Cihaz siraliCihaz : kopya) {
            System.out.println(siraliCihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[indeks]);
            }
        }
    }
}