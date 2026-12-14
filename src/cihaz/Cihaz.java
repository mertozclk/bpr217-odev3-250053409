package cihaz;

//hata paketimizi importing yapalıms
import hata.*;
import hata.GecersizDegerException;

import java.util.Objects;

//akıllı ev cihaz yönetimi sistemi yapıcaz cihaz sınıfı abstract olacak ve comparable <Cihaz> arayüzünü kullanıcak
public abstract class Cihaz implements Comparable<Cihaz> {
    public static final int AZAMI_TOPLAM_GUC = 3500;
    private static int cihazSayisi = 0;
    //alanlarımız private olucak serino string final, ad string, oda string, gucWatt int, acik boolean(başlangıçta kapalı) ve her alanın getteri olucak
    private final String serino;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik;
    //serino uzunluğunu kontrol edicez null olmamalı ve başında "AE-" olmalı ve en fazla uzunluğu 7 olmalı karakterler için Character.isDigit(seriNo.charAt(i)) kullanılabilir
    //güç ise 1 ile 3000 watt arasında olmalı ikiside dahil geçersiz değerde gecersizdeğerexception fırlatılmalı
    //yapıcı metodumuz
    public Cihaz(String serino, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(serino)) {
            throw new GecersizDegerException(
                    serino + " " + ad + ": Gecersiz seri numarasi (AE- ve 4 rakamdan olusan 7 karakter olmali)."
            );
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(
                    serino + " " + ad + ": " + gucWatt + " W gecersiz, guc araligi 1-3000 W."
            );
        }
        this.serino = serino;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false; //baslangicta cihaz kapalı
        cihazSayisi++;
    }
    //oda adı verilmezse varsayılan olarak "Salon" atanacak
    public Cihaz(String serino, String ad, int gucWatt) {
        this(serino, ad, "Salon", gucWatt);
    }
    //şimdi seri numarasını kontrol eden bir metod yazalım
    private static boolean seriNoGecerliMi(String serino) {
        if (serino == null || serino.length() != 7 || !serino.startsWith("AE-")) {
            return false;
        }
        for (int sira = 3; sira < serino.length(); sira++) {
            if (!Character.isDigit(serino.charAt(sira))) {
                return false;
            }
        }
        return true;
    }

    //getter metodları
    public static int getCihazSayisi() {
        return cihazSayisi;
    }

    public String getSerino() {
        return serino;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean acikMi() {
        return acik;
    }

    public void ac() {
        this.acik = true;
    }

    public void kapat() {
        this.acik = false;
    }
    //şimdi equals ve hashcode metodlarını override edelim serino eşitliği ile kontrol edicez
    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) {
            return true;
        }
        if (!(nesne instanceof Cihaz)) {
            return false;
        }
        Cihaz digerCihaz = (Cihaz) nesne;
        return Objects.equals(this.serino, digerCihaz.serino);
    }
    //hashcode metodunu override edelim serino eşitliği ile kontrol edicez
    @Override
    public int hashCode() {
        return Objects.hash(serino);
    }
    //Comparable arayüzünü implement edicez gucWatt alanına göre sıralama yapıcaz
    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }
    //toString metodunu override edelim serino, ad, oda, gucWatt ve acikMi alanlarını yazdıralım
    @Override
    public String toString() {
        String durumEtiketi = acik ? "Acik" : "Kapali";
        return serino + " | " + ad + " | Oda: " + oda + " | Guc: " + gucWatt + " W | Durum: " + durumEtiketi;
    }

}