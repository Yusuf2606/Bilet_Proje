package biletIslemleri;

public class ÖğrenciBilet extends Bilet implements indirimOranı {
    @Override
    public double oran() {
        return 40;
    }

    @Override
    public String yolcuTipi() {
        return "Öğrenci";
    }

    @Override
    public double biletUcretiHesaplama() {
        return (1 - oran() / 100) * 1000;
    }
}
