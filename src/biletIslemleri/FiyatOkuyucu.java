package biletIslemleri;

import java.io.*;
import java.util.*;

/**
 * Dosyadan bilet fiyatlarını okur ve sıralar.
 */
public class FiyatOkuyucu {

    private static List<Guzergah> cachedList = null;

    /**
     * Güzergah bilgisi (nereden-nereye, fiyat, firma, saat, kapasite, dolu)
     */
    public static class Guzergah implements Comparable<Guzergah> {
        private String nereden;
        private String nereye;
        private double fiyat;
        private String firma;
        private String saat;
        private int kapasite;
        private int doluKoltuk;

        public Guzergah(String nereden, String nereye, double fiyat) {
            this(nereden, nereye, fiyat, "Standart", "09:00", 45, 20);
        }

        public Guzergah(String nereden, String nereye, double fiyat, String firma, String saat) {
            this(nereden, nereye, fiyat, firma, saat, 45, 20);
        }

        public Guzergah(String nereden, String nereye, double fiyat, String firma, String saat, int kapasite, int doluKoltuk) {
            this.nereden = nereden;
            this.nereye = nereye;
            this.fiyat = fiyat;
            this.firma = firma;
            this.saat = saat;
            this.kapasite = kapasite;
            this.doluKoltuk = doluKoltuk;
        }
        
        public void koltukDoldur() {
            if (doluKoltuk < kapasite) {
                doluKoltuk++;
            }
        }

        public String getNereden() { return nereden; }
        public String getNereye() { return nereye; }
        public double getFiyat() { return fiyat; }
        public String getFirma() { return firma; }
        public String getSaat() { return saat; }
        public int getKapasite() { return kapasite; }
        public int getDoluKoltuk() { return doluKoltuk; }
        public int getBosKoltuk() { return kapasite - doluKoltuk; }
        public boolean isDolu() { return doluKoltuk >= kapasite; }

        @Override
        public int compareTo(Guzergah other) {
            return Double.compare(this.fiyat, other.fiyat);
        }

        @Override
        public String toString() {
            return nereden + " → " + nereye + " | " + firma + " | " + saat + " | " + fiyat + " TL | Boş: " + getBosKoltuk();
        }
    }

    /**
     * Dosyadan güzergah verilerini okur.
     * Format: Nereden-Nereye,Fiyat,Firma,Saat,Kapasite,DoluKoltuk
     * Her çağrıda dosyadan taze veri okur (cache yok).
     */
    public static List<Guzergah> dosyadanOku() {
        List<Guzergah> liste = new ArrayList<>();
        
        try {
            // Her zaman src/data/ dizininden oku (dinamik güncelleme için)
            File f = new File("src/data/bilet_fiyatlari.txt");
            if (f.exists()) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(f), "UTF-8"));
                String satir;
                while ((satir = reader.readLine()) != null) {
                    satir = satir.trim();
                    if (satir.isEmpty()) continue;
                    
                    String[] parcalar = satir.split(",");
                    if (parcalar.length >= 2) {
                        String[] sehirler = parcalar[0].split("-");
                        if (sehirler.length >= 2) {
                            String nereden = sehirler[0].trim();
                            String nereye = sehirler[1].trim();
                            double fiyat = Double.parseDouble(parcalar[1].trim());
                            
                            String firma = parcalar.length >= 3 ? parcalar[2].trim() : "Standart";
                            String saat = parcalar.length >= 4 ? parcalar[3].trim() : "09:00";
                            int kapasite = parcalar.length >= 5 ? Integer.parseInt(parcalar[4].trim()) : 45;
                            int doluKoltuk = parcalar.length >= 6 ? Integer.parseInt(parcalar[5].trim()) : 20;
                            
                            liste.add(new Guzergah(nereden, nereye, fiyat, firma, saat, kapasite, doluKoltuk));
                        }
                    }
                }
                reader.close();
            }
        } catch (Exception e) {
            System.err.println("Dosya okuma hatası: " + e.getMessage());
        }
        
        // Dosya boşsa veya okunamadıysa varsayılan veriler
        if (liste.isEmpty()) {
            liste.add(new Guzergah("Ankara", "Istanbul", 500, "Yıldız Tur", "09:00", 45, 30));
            liste.add(new Guzergah("Ankara", "Istanbul", 480, "Güneş Seyahat", "12:00", 40, 25));
        }
        
        cachedList = liste;
        return liste;
    }

    public static void bubbleSortFiyat(List<Guzergah> liste) {
        int n = liste.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (liste.get(j).getFiyat() > liste.get(j + 1).getFiyat()) {
                    Guzergah temp = liste.get(j);
                    liste.set(j, liste.get(j + 1));
                    liste.set(j + 1, temp);
                }
            }
        }
    }

    public static List<Guzergah> okuVeSirala() {
        List<Guzergah> liste = dosyadanOku();
        bubbleSortFiyat(liste);
        return liste;
    }

    /**
     * Cache'i temizler, bir sonraki okumada dosyadan taze veri alınır.
     */
    public static void cacheTemizle() {
        cachedList = null;
    }

    /**
     * Yeni sefer ekler ve cache'e dahil eder.
     * Dinamik oluşturulan seferler için kullanılır.
     */
    public static void seferEkle(Guzergah sefer) {
        if (cachedList == null) {
            dosyadanOku();
        }
        if (cachedList != null) {
            // Aynı sefer zaten var mı kontrol et
            boolean varMi = false;
            for (Guzergah g : cachedList) {
                if (g.getNereden().equals(sefer.getNereden()) && 
                    g.getNereye().equals(sefer.getNereye()) &&
                    g.getFirma().equals(sefer.getFirma()) &&
                    g.getSaat().equals(sefer.getSaat())) {
                    varMi = true;
                    break;
                }
            }
            if (!varMi) {
                cachedList.add(sefer);
            }
        }
    }

    /**
     * Güzergah listesini dosyaya yazar.
     * Format: Nereden-Nereye,Fiyat,Firma,Saat,Kapasite,DoluKoltuk
     */
    public static void dosyayaYaz() {
        if (cachedList == null || cachedList.isEmpty()) return;
        
        try {
            // Önce src/data/ dizinine yazmayı dene
            File f = new File("src/data/bilet_fiyatlari.txt");
            if (!f.getParentFile().exists()) {
                f.getParentFile().mkdirs();
            }
            
            PrintWriter writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(f), "UTF-8"));
            for (Guzergah g : cachedList) {
                writer.println(g.getNereden() + "-" + g.getNereye() + "," + 
                             (int) g.getFiyat() + "," + 
                             g.getFirma() + "," + 
                             g.getSaat() + "," + 
                             g.getKapasite() + "," + 
                             g.getDoluKoltuk());
            }
            writer.close();
            System.out.println("Bilet verileri dosyaya kaydedildi: " + f.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Dosya yazma hatası: " + e.getMessage());
        }
    }
}
