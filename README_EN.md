# 🚌 Bus Ticket Reservation System

A modern and user-friendly **Java Swing** based bus ticket purchasing application.

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk)
![Swing](https://img.shields.io/badge/GUI-Swing-blue?style=flat-square)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-green?style=flat-square)

---

## 📋 Table of Contents

- [About the Project](#-about-the-project)
- [Features](#-features)
- [Screenshots](#-screenshots)
- [Architecture](#-architecture)
- [Installation](#-installation)
- [Usage](#-usage)
- [Project Structure](#-project-structure)
- [Technical Details](#-technical-details)
- [Contributing](#-contributing)

---

## 🎯 About the Project

This project is a bus ticket reservation system developed using **Object-Oriented Programming (OOP)** principles and **Java Swing** technology. Users can:

- Select departure and arrival points
- Filter available trips by date and time
- Purchase discounted tickets for different passenger types (student, senior, teacher, etc.)
- Complete transactions with multiple payment methods
- View ticket summary

---

## ✨ Features

### 🎨 User Interface
- **Dark/Light Mode**: Dark and light theme support
- **Modern Design**: Gradient backgrounds and rounded corners
- **Responsive Layout**: Fixed 950x700 window size
- **Navigation Panel**: 5-step visual progress indicator
- **Dynamic Images**: Travel photos loaded in background with SwingWorker

### 🚌 Ticket Operations
- **200+ Routes**: Various bus routes across Turkey
- **7 Different Companies**: Mavi Yolcu, Yıldız Express, Başkent Turizm, etc.
- **Dynamic Seat Tracking**: Real-time available seat count
- **Price Sorting**: Bubble Sort algorithm for price-based sorting

### 💰 Discount System

| Passenger Type | Discount Rate |
|----------------|---------------|
| Full Fare | 0% |
| Teacher | 25% |
| Student | 40% |
| Senior | 50% |
| Veteran's Family | 90% |
| Martyr's Family | 100% (Free) |

### 💳 Payment Options
- Credit Card / Debit Card
- Bank Transfer / EFT
- Cash (At Terminal)

### 🔍 Search and Sort
- **Recursive Binary Search**: Search by company name
- **Recursive Insertion Sort**: Alphabetical sorting by name
- **Bubble Sort**: Sorting by price

---

## 📸 Screenshots

The application consists of 5 main screens:

1. **Welcome Page**: Dynamic travel images and tips
2. **Ticket Purchase Page**: Passenger info and route selection
3. **Available Tickets**: Table view of available trips
4. **Payment Screen**: Payment method selection and info entry
5. **Ticket Summary**: Details of the purchased ticket

---

## 🏗 Architecture

The project extensively uses **Object-Oriented Programming** principles:

### Class Hierarchy

```
Bilet (Ticket - abstract)
├── TamBilet (Full Fare Ticket)
├── ÖğrenciBilet (Student Ticket)
├── ÖğretmenBilet (Teacher Ticket)
├── EmekliBilet (Senior Ticket)
├── GaziYakiniBilet (Veteran's Family Ticket)
└── SehitYakiniBilet (Martyr's Family Ticket)

interface indirimOranı (discountRate)
└── oran(): double
```

### OOP Concepts

| Concept | Usage |
|---------|-------|
| **Abstraction** | `Bilet` abstract class |
| **Inheritance** | All ticket types extend `Bilet` |
| **Polymorphism** | `biletUcretiHesaplama()` method override |
| **Interface** | `indirimOranı` interface |
| **Composition** | `Yolcu` has-a `Bilet` relationship |
| **Encapsulation** | Private fields + getter/setter |

---

## 🚀 Installation

### Requirements

- **Java JDK 17** or higher
- **NetBeans IDE** (recommended) or any Java IDE

### Steps

1. **Clone the project:**
   ```bash
   git clone https://github.com/Yusuf2606/Bilet_Proje.git
   cd Bilet_Proje
   ```

2. **Open with NetBeans:**
   - Select the project directory from `File > Open Project`

3. **Run:**
   - `Run > Run Project (F6)` or:
   ```bash
   ant run
   ```

### Manual Compilation

```bash
# Compile
javac -encoding UTF-8 -d build/classes src/**/*.java

# Run
java -cp build/classes projeicindosya.ProjeIcinDosya
```

---

## 📖 Usage

### 1. Welcome Page
- Dynamic travel images and tips are displayed
- Click "Continue" button to proceed

### 2. Ticket Purchase
- **Departure City**: Select city from dropdown
- **Arrival City**: Select destination city from dropdown
- **Date**: Select travel date from calendar
- **Passenger Info**: Enter name, surname and passenger type
- Click "Continue" button

### 3. Ticket Selection
- Available trips are displayed in a table
- Click on a trip row to select
- View price, company, time and available seats

### 4. Payment
- Select your payment method
- Enter required information
- Click "Complete Payment" button

### 5. Ticket Summary
- View all details of the purchased ticket
- You can return to start for a new ticket

---

## 📁 Project Structure

```
Bilet_Proje/
├── src/
│   ├── biletIslemleri/           # Business logic classes
│   │   ├── Bilet.java            # Abstract ticket class
│   │   ├── TamBilet.java         # Full fare ticket (0% discount)
│   │   ├── ÖğrenciBilet.java     # Student ticket (40%)
│   │   ├── ÖğretmenBilet.java    # Teacher ticket (25%)
│   │   ├── EmekliBilet.java      # Senior ticket (50%)
│   │   ├── GaziYakiniBilet.java  # Veteran's family (90%)
│   │   ├── SehitYakiniBilet.java # Martyr's family (100%)
│   │   ├── Yolcu.java            # Passenger class (Composition)
│   │   ├── FiyatOkuyucu.java     # File I/O and sorting
│   │   └── indirimOranı.java     # Discount interface
│   │
│   ├── frame/                     # GUI components
│   │   ├── Giris_Sayfasi.java           # Main welcome screen
│   │   ├── Bilet_Alim_Sayfasi.java      # Ticket purchase form
│   │   ├── Uygun_Bilet_Goruntuleme_Sayfasi.java  # Trip list
│   │   ├── Odeme_Yontemi_Secimi.java    # Payment method selection
│   │   ├── Odeme_Ekrani.java            # Payment process
│   │   ├── Bilet_Bilgilerini_Goruntuleme.java   # Ticket summary
│   │   ├── NavigasyonPanel.java         # Step indicator
│   │   ├── TemaYonetici.java            # Dark/Light mode
│   │   ├── UyariDialog.java             # Custom alert dialogs
│   │   └── GuvenlikSorusu.java          # Security verification
│   │
│   ├── proje/sort_search/         # Algorithm implementations
│   │   ├── IsmeGoreSort.java      # Recursive Insertion Sort
│   │   └── IsmeGoreSearch.java    # Recursive Binary Search
│   │
│   ├── projeicindosya/            # Main application
│   │   └── ProjeIcinDosya.java    # main() entry point
│   │
│   └── data/                      # Data files
│       ├── bilet_fiyatlari.txt    # Trip and price data
│       ├── mesajlar.txt           # Tip messages
│       └── anket_sonuclari.txt    # Survey data
│
├── gorseller/                     # Travel images (JPG)
├── build.xml                      # Ant build file
├── manifest.mf                    # JAR manifest
├── README.md                      # Turkish documentation
└── README_EN.md                   # This file (English)
```

---

## 🔧 Technical Details

### File Formats

#### bilet_fiyatlari.txt
```
From-To,Price,Company,Time,Capacity,OccupiedSeats
Eskişehir-Ankara,150,Mavi Yolcu,07:00,42,8
Ankara-Istanbul,450,Yıldız Express,06:00,50,27
```

#### mesajlar.txt
```
Please keep your seatbelt fastened during the journey.
Have a pleasant trip.
```

### Important Classes

#### FiyatOkuyucu (PriceReader)
- `dosyadanOku()`: Reads route data from TXT file
- `bubbleSortFiyat()`: Sorts by price
- `dosyayaYaz()`: Saves current data to file
- `Guzergah`: Nested class - holds trip information

#### TemaYonetici (ThemeManager)
- Singleton-like static structure
- `isDarkMode()` / `setDarkMode()`: Theme control
- `getAnaRenk()`, `getArkaplanRenk()`: Returns theme colors

#### NavigasyonPanel (NavigationPanel)
- 5-step visual navigation
- `sayfayaErisimVar()`: Step access control
- Custom painting for circles and lines

### Asynchronous Operations
- **SwingWorker**: Background image loading
- Prevents UI thread blocking
- `doInBackground()` and `done()` methods

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/NewFeature`)
3. Commit your changes (`git commit -m 'Added new feature'`)
4. Push to the branch (`git push origin feature/NewFeature`)
5. Open a Pull Request

---

## 📝 License

This project was developed for educational purposes.

---

## 👨‍💻 Developer

**Yusuf Karav**

---

## 🙏 Acknowledgments

- [Pexels](https://www.pexels.com/) - For travel images
- Java Swing community

---

<div align="center">
  <sub>⭐ Don't forget to star this project if you liked it!</sub>
</div>
