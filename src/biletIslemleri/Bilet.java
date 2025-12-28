package biletIslemleri;

/**
 * Bilet abstract sınıfı
 * @author Yusuf Fuad
 */
public abstract class Bilet {

    public Bilet() {
    }

    public abstract double biletUcretiHesaplama();

    public abstract String yolcuTipi();
}
