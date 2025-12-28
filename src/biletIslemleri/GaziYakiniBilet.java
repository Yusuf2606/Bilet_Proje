package biletIslemleri;

public class GaziYakiniBilet extends Bilet implements indirimOranı {

    @Override
    public double oran() {
        return 90;
    }

    @Override
    public double biletUcretiHesaplama() {
        return (1 - oran() / 100) * 1000;
    }

    @Override
    public String yolcuTipi() {
        return " Gazi Yakını ";
    }
}
