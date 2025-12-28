package biletIslemleri;

public class SehitYakiniBilet extends Bilet implements indirimOranı {

    @Override
    public double biletUcretiHesaplama() {
        return (1 - oran() / 100) * 1000;
    }

    @Override
    public String yolcuTipi() {
        return " Şehit Yakını ";
    }

    @Override
    public double oran() {
        return 100;
    }
}
