# 🚌 Otobüs Bilet Rezervasyon Sistemi

Modern ve kullanıcı dostu bir **Java Swing** tabanlı otobüs bilet satın alma uygulaması.

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk)
![Swing](https://img.shields.io/badge/GUI-Swing-blue?style=flat-square)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-green?style=flat-square)

---

## 📋 İçindekiler

- [Proje Hakkında](#-proje-hakkında)
- [Özellikler](#-özellikler)
- [Ekran Görüntüleri](#-ekran-görüntüleri)
- [Mimari Yapı](#-mimari-yapı)
- [Kurulum](#-kurulum)
- [Kullanım](#-kullanım)
- [Proje Yapısı](#-proje-yapısı)
- [Teknik Detaylar](#-teknik-detaylar)
- [Katkıda Bulunma](#-katkıda-bulunma)

---

## 🎯 Proje Hakkında

Bu proje, **Nesne Yönelimli Programlama (OOP)** prensiplerini ve **Java Swing** teknolojisini kullanarak geliştirilmiş bir otobüs bilet rezervasyon sistemidir. Kullanıcılar:

- Kalkış ve varış noktalarını seçebilir
- Uygun seferleri tarih ve saate göre filtreleyebilir
- Farklı yolcu tiplerinden (öğrenci, emekli, öğretmen vb.) biletlerini indirimli alabilir
- Birden fazla ödeme yöntemi ile işlem yapabilir
- Bilet özetini görüntüleyebilir

---

## ✨ Özellikler

### 🎨 Kullanıcı Arayüzü
- **Dark/Light Mode**: Koyu ve açık tema desteği
- **Modern Tasarım**: Gradient arka planlar ve yumuşak köşeler
- **Responsive Layout**: 950x700 sabit pencere boyutu
- **Navigasyon Paneli**: 5 adımlı görsel ilerleme göstergesi
- **Dinamik Görseller**: SwingWorker ile arka planda yüklenen seyahat fotoğrafları

### 🚌 Bilet İşlemleri
- **200+ Güzergah**: Türkiye genelinde çeşitli otobüs rotaları
- **7 Farklı Firma**: Mavi Yolcu, Yıldız Express, Başkent Turizm vb.
- **Dinamik Koltuk Takibi**: Gerçek zamanlı boş koltuk sayısı
- **Fiyat Sıralama**: Bubble Sort algoritması ile fiyata göre sıralama

### 💰 İndirim Sistemi

| Yolcu Tipi | İndirim Oranı |
|------------|---------------|
| Tam Bilet | %0 |
| Öğretmen | %25 |
| Öğrenci | %40 |
| Emekli | %50 |
| Gazi Yakını | %90 |
| Şehit Yakını | %100 (Ücretsiz) |

### 💳 Ödeme Seçenekleri
- Kredi Kartı / Banka Kartı
- Havale / EFT
- Nakit (Terminal'de)

### 🔍 Arama ve Sıralama
- **Recursive Binary Search**: Firma adına göre arama
- **Recursive Insertion Sort**: İsme göre alfabetik sıralama
- **Bubble Sort**: Fiyata göre sıralama

---

## 📸 Ekran Görüntüleri

Uygulama 5 ana ekrandan oluşur:

1. **Giriş Sayfası**: Dinamik seyahat görselleri ve tavsiye yazıları
2. **Bilet Alım Sayfası**: Yolcu bilgileri ve güzergah seçimi
3. **Uygun Biletler**: Mevcut seferlerin tablo görünümü
4. **Ödeme Ekranı**: Ödeme yöntemi seçimi ve bilgi girişi
5. **Bilet Özeti**: Satın alınan biletin detayları

---

## 🏗 Mimari Yapı

Proje **Nesne Yönelimli Programlama** ilkelerini yoğun şekilde kullanır:

### Sınıf Hiyerarşisi

```
Bilet (abstract)
├── TamBilet
├── ÖğrenciBilet
├── ÖğretmenBilet
├── EmekliBilet
├── GaziYakiniBilet
└── SehitYakiniBilet

interface indirimOranı
└── oran(): double
```

### OOP Kavramları

| Kavram | Kullanım |
|--------|----------|
| **Abstraction** | `Bilet` abstract sınıfı |
| **Inheritance** | Tüm bilet türleri `Bilet`'ten türetilir |
| **Polymorphism** | `biletUcretiHesaplama()` metodu override |
| **Interface** | `indirimOranı` interface'i |
| **Composition** | `Yolcu` has-a `Bilet` ilişkisi |
| **Encapsulation** | Private alanlar + getter/setter |

---

## 🚀 Kurulum

### Gereksinimler

- **Java JDK 17** veya üzeri
- **NetBeans IDE** (önerilen) veya herhangi bir Java IDE

### Adımlar

1. **Projeyi klonlayın:**
   ```bash
   git clone https://github.com/kullanici/Bilet_Proje.git
   cd Bilet_Proje
   ```

2. **NetBeans ile açın:**
   - `File > Open Project` menüsünden proje dizinini seçin

3. **Çalıştırın:**
   - `Run > Run Project (F6)` veya:
   ```bash
   ant run
   ```

### Manuel Derleme

```bash
# Derleme
javac -encoding UTF-8 -d build/classes src/**/*.java

# Çalıştırma
java -cp build/classes projeicindosya.ProjeIcinDosya
```

---

## 📖 Kullanım

### 1. Giriş Sayfası
- Dinamik seyahat görselleri ve tavsiyeler görüntülenir
- "İlerle" butonuna tıklayarak devam edin

### 2. Bilet Alım
- **Kalkış Yeri**: Dropdown'dan şehir seçin
- **Varış Yeri**: Dropdown'dan hedef şehir seçin
- **Tarih**: Takvimden seyahat tarihi seçin
- **Yolcu Bilgileri**: Ad, soyad ve yolcu tipini girin
- "Devam Et" butonuna tıklayın

### 3. Bilet Seçimi
- Uygun seferler tablo halinde gösterilir
- Bir sefer satırına tıklayarak seçin
- Fiyat, firma, saat ve boş koltuk bilgilerini görüntüleyin

### 4. Ödeme
- Ödeme yönteminizi seçin
- Gerekli bilgileri girin
- "Ödemeyi Tamamla" butonuna tıklayın

### 5. Bilet Özeti
- Satın alınan biletin tüm detaylarını görüntüleyin
- Yeni bilet almak için başa dönebilirsiniz

---

## 📁 Proje Yapısı

```
Bilet_Proje/
├── src/
│   ├── biletIslemleri/           # İş mantığı sınıfları
│   │   ├── Bilet.java            # Abstract bilet sınıfı
│   │   ├── TamBilet.java         # Tam bilet (%0 indirim)
│   │   ├── ÖğrenciBilet.java     # Öğrenci bileti (%40)
│   │   ├── ÖğretmenBilet.java    # Öğretmen bileti (%25)
│   │   ├── EmekliBilet.java      # Emekli bileti (%50)
│   │   ├── GaziYakiniBilet.java  # Gazi yakını (%90)
│   │   ├── SehitYakiniBilet.java # Şehit yakını (%100)
│   │   ├── Yolcu.java            # Yolcu sınıfı (Composition)
│   │   ├── FiyatOkuyucu.java     # Dosya I/O ve sıralama
│   │   └── indirimOranı.java     # İndirim interface'i
│   │
│   ├── frame/                     # GUI bileşenleri
│   │   ├── Giris_Sayfasi.java           # Ana giriş ekranı
│   │   ├── Bilet_Alim_Sayfasi.java      # Bilet satın alma formu
│   │   ├── Uygun_Bilet_Goruntuleme_Sayfasi.java  # Sefer listesi
│   │   ├── Odeme_Yontemi_Secimi.java    # Ödeme yöntemi seçimi
│   │   ├── Odeme_Ekrani.java            # Ödeme işlemi
│   │   ├── Bilet_Bilgilerini_Goruntuleme.java   # Bilet özeti
│   │   ├── NavigasyonPanel.java         # Adım göstergesi
│   │   ├── TemaYonetici.java            # Dark/Light mode
│   │   ├── UyariDialog.java             # Özel uyarı diyalogları
│   │   └── GuvenlikSorusu.java          # Güvenlik doğrulama
│   │
│   ├── proje/sort_search/         # Algoritma uygulamaları
│   │   ├── IsmeGoreSort.java      # Recursive Insertion Sort
│   │   └── IsmeGoreSearch.java    # Recursive Binary Search
│   │
│   ├── projeicindosya/            # Ana uygulama
│   │   └── ProjeIcinDosya.java    # main() giriş noktası
│   │
│   └── data/                      # Veri dosyaları
│       ├── bilet_fiyatlari.txt    # Sefer ve fiyat verileri
│       ├── mesajlar.txt           # Tavsiye mesajları
│       └── anket_sonuclari.txt    # Anket verileri
│
├── gorseller/                     # Seyahat görselleri (JPG)
├── build.xml                      # Ant build dosyası
├── manifest.mf                    # JAR manifest
└── README.md                      # Bu dosya
```

---

## 🔧 Teknik Detaylar

### Dosya Formatları

#### bilet_fiyatlari.txt
```
Nereden-Nereye,Fiyat,Firma,Saat,Kapasite,DoluKoltuk
Eskişehir-Ankara,150,Mavi Yolcu,07:00,42,8
Ankara-İstanbul,450,Yıldız Express,06:00,50,27
```

#### mesajlar.txt
```
Yolculuk esnasında emniyet kemerinizi takılı tutunuz.
Keyifli yolculuklar dileriz.
```

### Önemli Sınıflar

#### FiyatOkuyucu
- `dosyadanOku()`: TXT dosyasından güzergah verilerini okur
- `bubbleSortFiyat()`: Fiyata göre sıralar
- `dosyayaYaz()`: Güncel verileri dosyaya kaydeder
- `Guzergah`: Nested class - sefer bilgilerini tutar

#### TemaYonetici
- Singleton pattern benzeri static yapı
- `isDarkMode()` / `setDarkMode()`: Tema kontrolü
- `getAnaRenk()`, `getArkaplanRenk()`: Tema renklerini döndürür

#### NavigasyonPanel
- 5 adımlı görsel navigasyon
- `sayfayaErisimVar()`: Adım erişim kontrolü
- Custom painting ile daire ve çizgi render

### Asenkron İşlemler
- **SwingWorker**: Görsellerin arka planda yüklenmesi
- UI thread blokajı önlenir
- `doInBackground()` ve `done()` metotları

---

## 🤝 Katkıda Bulunma

1. Fork yapın
2. Feature branch oluşturun (`git checkout -b feature/YeniOzellik`)
3. Değişikliklerinizi commit edin (`git commit -m 'Yeni özellik eklendi'`)
4. Branch'i push edin (`git push origin feature/YeniOzellik`)
5. Pull Request açın

---

## 📝 Lisans

Bu proje eğitim amaçlı geliştirilmiştir.

---

## 👨‍💻 Geliştirici

**Yusuf Fuad**

---

## 🙏 Teşekkürler

- [Pexels](https://www.pexels.com/) - Seyahat görselleri için
- Java Swing topluluğu

---

<div align="center">
  <sub>⭐ Bu projeyi beğendiyseniz yıldız vermeyi unutmayın!</sub>
</div>
