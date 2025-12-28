package biletIslemleri;

public class EmekliBilet extends Bilet implements indirimOranı {
    @Override
    public double oran() {
        return 50;
    }

    @Override
    public double biletUcretiHesaplama() {
        return (1 - oran() / 100) * 1000;
    }

    public EmekliBilet() {
        super();
    }

    @Override
    public String yolcuTipi() {
        return "Emekli";
    }
}
