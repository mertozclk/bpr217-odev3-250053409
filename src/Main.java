//main metodumuzu yazıyoruz
import cihaz.*;
import hata.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 3 | Mert Özçelik | 250053409");

        EvYoneticisi yonetici = new EvYoneticisi();

        //En az 6 cihaz oluşturalım her türden en az 1 tane olsun
        AkilliLamba salonLambasi = new AkilliLamba("AE-0001", "Salon Lambası", 20, 75); // kisa yapici ("Salon")
        AkilliLamba yatakLambasi = new AkilliLamba("AE-0002", "Yatak Lambası", "Yatak Odası", 15, 60);
        Klima salonKlimasi = new Klima("AE-0003", "Salon Kliması", "Salon", 1400);
        Firin mutfakFirini = new Firin("AE-0004", "Ankastre Fırın", "Mutfak", 2000);
        CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-0005", "Camaşır Makinesi", "Banyo", 1200);
        Klima calismaKlimasi = new Klima("AE-0006", "Calışma Odası Kliması", "Calışma Odası", 1100);
        //cihazları evyöneticisine ekleyelim ve cihaz sayısını yazdıralım
        Cihaz[] baslangicCihazlari = {
                salonLambasi, yatakLambasi, salonKlimasi, mutfakFirini, camasirMakinesi, calismaKlimasi
        };
        for (Cihaz siradakiCihaz : baslangicCihazlari) {
            try {
                yonetici.cihazEkle(siradakiCihaz);
            } catch (IllegalArgumentException hata) {
                System.out.println("Ekleme hatası: " + hata.getMessage());
            }
        }

        System.out.println("Oluşturulan toplam cihaz sayısı: " + Cihaz.getCihazSayisi());

        // aynı seri numarasıyla yeni bir cihaz oluşturalım ve hem == hem equals ile karşılaştıralım, ardından ev yöneticisine eklemeye çalışalım
        AkilliLamba kopyaSeriLamba = new AkilliLamba("AE-0001", "Yedek Salon Lambası", "Salon", 25, 40);
        System.out.println("Aynı seri no (==) karşılaştırması: " + (salonLambasi == kopyaSeriLamba));
        System.out.println("Aynı seri no (equals) karşılaştırması: " + salonLambasi.equals(kopyaSeriLamba));

        try {
            yonetici.cihazEkle(kopyaSeriLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("düdük cihaz yakalandı -> " + hata.getMessage());
        }

        // cihazları açalım ve toplam güçü kontrol edelim 3500 den fazla çıkması lazım hata vericekkk
        String[] seriNumaralari = {"AE-0001", "AE-0002", "AE-0003", "AE-0004", "AE-0005", "AE-0006"};
        for (String seriNo : seriNumaralari) {
            try {
                yonetici.cihazAc(seriNo);
                System.out.println("Acildi: " + seriNo + " | Acik toplam guc: " + yonetici.acikCihazlarinToplamGucu() + " W");
            } catch (AsiriYukException hata) {
                System.out.println("Asiri yuk engellendi (" + seriNo + " acilamadi) -> " + hata.getMessage());
            } catch (IllegalArgumentException hata) {
                System.out.println("Cihaz acma hatasi -> " + hata.getMessage());
            }
        }

        // klima kapalıyken try cath ile sicaklik ayarlamayı deneyeceğiz ve CihazKapaliException yakalayacağız
        salonKlimasi.kapat();
        System.out.println("--- Klima kapalı iken sıcaklık ayar denemesi ---");
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " C");
        } catch (CihazKapaliException hata) {
            System.out.println("Yakalanan hata -> " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        try {
            yonetici.cihazAc("AE-0003");
        } catch (AsiriYukException hata) {
            System.out.println("Klima açılırken aşırı yük -> " + hata.getMessage());
        }
        // klima açıldıktan sonra sıcaklık ayarlamayı tekrar deneyelim
        System.out.println("--- Klima açık/mevcut durumda sıcaklık ayar denemesi ---");
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " C");
        } catch (CihazKapaliException hata) {
            System.out.println("Yakalanan hata -> " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        // salonun lambayı geçersiz parlaklığa alıp hata yakalamayı deneyelim
        try {
            salonLambasi.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("Geçersiz parlaklık yakalandı -> " + hata.getMessage());
        }

        // sicaklikayarlanabilir cihazları bir diziye koyup 210 derece ayarlamayı deneyelim ve GecersizDegerException yakalayalım
        SicaklikAyarlanabilir[] ayarlanabilirCihazlar = {salonKlimasi, mutfakFirini};
        for (SicaklikAyarlanabilir ayarlanabilir : ayarlanabilirCihazlar) {
            try {
                ayarlanabilir.sicaklikAyarla(210);
                System.out.println("Yeni sıcaklık ayarlandı: " + ayarlanabilir.getSicaklik() + " C");
            } catch (CihazKapaliException hata) {
                System.out.println("Ayarlanabilir cihaz kapalı -> " + hata.getMessage());
            } catch (GecersizDegerException hata) {
                System.out.println("Ayarlanabilir cihaz geçersiz değer -> " + hata.getMessage());
            }
        }

        // gücüne göre sıralı yazdırma ve sıcaklığı ayarlanabilen cihazları yazdıralım bide
        System.out.println("--- Cihazların Gücüne Göre Sıralı Listesi ---");
        yonetici.gucuneGoreSiraliYazdir();

        System.out.println("--- Sıcaklık Ayarlanabilen Cihazlar ---");
        yonetici.sicaklikAyarlanabilenleriYazdir();
    }
}