package hata;
//şimdi gecersiz değer exception sınıfımızı yazıyoruz
public class GecersizDegerException extends RuntimeException {
    public GecersizDegerException(String message) {
        super(message);
    }
}