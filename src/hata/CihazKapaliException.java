//şimdi de cihazkapaliexception sınıfımızı yazıyoruz
package hata;
public class CihazKapaliException extends Exception {
    public CihazKapaliException(String message) {
        super(message);
    }
}