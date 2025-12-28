package biletIslemleri;

/**
 * Yolcu sınıfı - Composition örneği: Yolcu has-a Bilet
 */
public class Yolcu {
    
    private String isim;
    private String soyisim;
    private Bilet bilet;  // has-a ilişkisi (Composition)
    private String nereden;
    private String nereye;
    private String tarih;
    private String saat;

    public Yolcu() {
    }

    public Yolcu(String isim, String soyisim) {
        this.isim = isim;
        this.soyisim = soyisim;
    }

    // --- Bilet Composition ---
    
    /**
     * Yolcuya bilet atar (has-a ilişkisi).
     */
    public void biletAta(Bilet bilet) {
        this.bilet = bilet;
    }

    /**
     * Yolcunun biletini döndürür.
     */
    public Bilet getBilet() {
        return bilet;
    }

    /**
     * Yolcunun bilet fiyatını hesaplar.
     */
    public double biletFiyatiHesapla() {
        if (bilet != null) {
            return bilet.biletUcretiHesaplama();
        }
        return 0.0;
    }

    /**
     * Yolcunun bilet türünü döndürür.
     */
    public String biletTuru() {
        if (bilet != null) {
            return bilet.yolcuTipi();
        }
        return "Bilet Yok";
    }

    // --- Getters & Setters ---

    public String getIsim() { return isim; }
    public void setIsim(String isim) { this.isim = isim; }

    public String getSoyisim() { return soyisim; }
    public void setSoyisim(String soyisim) { this.soyisim = soyisim; }

    public String getTamIsim() { return isim + " " + soyisim; }

    public String getNereden() { return nereden; }
    public void setNereden(String nereden) { this.nereden = nereden; }

    public String getNereye() { return nereye; }
    public void setNereye(String nereye) { this.nereye = nereye; }

    public String getTarih() { return tarih; }
    public void setTarih(String tarih) { this.tarih = tarih; }

    public String getSaat() { return saat; }
    public void setSaat(String saat) { this.saat = saat; }

    private FiyatOkuyucu.Guzergah secilenSefer;

    public FiyatOkuyucu.Guzergah getSecilenSefer() { return secilenSefer; }
    public void setSecilenSefer(FiyatOkuyucu.Guzergah secilenSefer) { this.secilenSefer = secilenSefer; }

    @Override
    public String toString() {
        return "Yolcu: " + getTamIsim() + 
               ", Bilet: " + biletTuru() + 
               ", Fiyat: " + biletFiyatiHesapla() + " TL";
    }
}
