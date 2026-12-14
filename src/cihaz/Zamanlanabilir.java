package cihaz;

public interface Zamanlanabilir {
    void zamanla(int dakika);
    int getKalanDakika();
    //Zamanlanabilir arayüzüne bir default metot ekleyin: zamanlayiciDurumu() kalan dakika 0 ise "Zamanlayıcı kurulu değil" , değilse "45 dk sonra kapanacak" gibi bir metin döndürsün.
    default String zamanlayiciDurumu() {
        int kalanDakika = getKalanDakika();
        if (kalanDakika == 0) {
            return "Zamanlayıcı kurulu değil";
        } else {
            return kalanDakika + " dk sonra kapanacak";
        }
    }
}