package biletIslemleri;

public class TamBilet extends Bilet implements indirimOranı {
    @Override
    public double oran() {
        return 0;
    }

    @Override
    public double biletUcretiHesaplama() {
        return 1000;
    }

    @Override
    public String yolcuTipi() {
        return "Tam Bilet";
    }
}
