# Halli-Santhe Digital

**A Hyper-Local Marketplace App for Village Artisans**

> *Your Village Market, Now Digital — Vocal for Local*

---

## Student Details

| Field | Details |
|-------|---------|
| **Name** | GOPALA KRISHNA RK |
| **USN** | 1ME22AI007 |
| **College** | MS Engineering College |
| **Academic Year** | 2025-2026 |
| **Project Title** | Android App Development - Halli-Santhe Digital (Retail) |

---

## About the Project

**Halli-Santhe Digital** is a digital catalog marketplace that connects local/village artisans with buyers. It digitizes the traditional Indian weekly market (_halli santhe_) experience, allowing artisans to list their handcrafted products and buyers to browse, search, and inquire about stock availability — all from their phones.

### The Problem
Local artisans have limited reach, selling only at weekly markets. Buyers don't know what is available until they travel there.

### The Solution
A mobile-first digital marketplace that promotes **"Vocal for Local"** by making local goods discoverable digitally.

---

## Features

- **Splash Screen** — Branded launch screen with app name and tagline
- **Product Catalog** — Browse products in a 2-column grid view with images, names, and prices
- **Category Filtering** — Filter products by category using horizontal scrollable chips (Pottery, Textiles, Handicrafts, Jewelry, Woodwork, Paintings, Food Items, Spices, Baskets & Weaving, Toys, Metalwork, etc.)
- **Add Product** — Artisans can upload products with Name, Price, Category, Description, and a compressed Photo
- **Product Detail View** — Full product details with a "Check Stock Availability" call-to-action button
- **Real-Time Search** — Search products by name with instant filtering
- **Empty State Handling** — Graceful UI when no products are uploaded
- **Image Compression** — Automatic image compression before storing to save device storage

---

## Tech Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Kotlin |
| **IDE** | Android Studio |
| **Min SDK** | API 24 (Android 7.0) |
| **Target SDK** | API 34 (Android 14) |
| **Database** | Room (Local SQLite) |
| **Image Loading** | Glide 4.16 |
| **UI Framework** | Material Design 3 |
| **Architecture** | MVVM (ViewModel + LiveData + Repository) |
| **RecyclerView** | GridLayoutManager (2 columns) |

---

## Project Structure

```
app/src/main/java/com/hallisanthe/digital/
├── HalliSantheApp.kt              # Application class
├── model/
│   └── Product.kt                  # Room Entity
├── database/
│   ├── ProductDao.kt               # Data Access Object
│   ├── AppDatabase.kt              # Room Database
│   └── ProductRepository.kt        # Repository pattern
├── adapter/
│   └── ProductAdapter.kt           # RecyclerView Adapter
├── ui/
│   ├── SplashActivity.kt           # Splash screen
│   ├── MainActivity.kt             # Home screen with grid + categories
│   ├── AddProductActivity.kt       # Add product form
│   ├── ProductDetailActivity.kt    # Product detail + Check Stock
│   ├── SearchActivity.kt           # Search with real-time filtering
│   └── ProductViewModel.kt         # ViewModel + Factory
└── util/
    └── ImageUtils.kt               # Image compression utility
```

---

## Screenshots

| Splash Screen | Home Screen | Add Product | Product Detail | Search |
|:---:|:---:|:---:|:---:|:---:|
| ![Splash](screenshots/splash.png) | ![Home](screenshots/home.png) | ![Add](screenshots/add_product.png) | ![Detail](screenshots/detail.png) | ![Search](screenshots/search.png) |

> _Add your screenshots to a `screenshots/` folder in the repository_

---

## How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/Halli-Santhe-Digital.git
   ```
2. Open the project in **Android Studio** (Arctic Fox or later)
3. When prompted, click **"Use JVM 17"** for Gradle JVM
4. Wait for Gradle sync to complete
5. Run on an emulator or physical device (API 24+)

---

## Download APK

> [Download Latest APK](https://github.com/YOUR_USERNAME/Halli-Santhe-Digital/releases/latest)

_Upload your built APK to GitHub Releases to enable this link._

### How to Generate APK:
1. In Android Studio: **Build > Build Bundle(s) / APK(s) > Build APK(s)**
2. APK will be at: `app/build/outputs/apk/debug/app-debug.apk`
3. Create a GitHub Release and attach the APK file

---

## Impact Goals

- **Economic Growth** — Connecting village artisans directly to urban consumers
- **Preserving Crafts** — Saving traditional arts (like Channapatna toys) by increasing sales
- **Digital Commerce** — Moving local markets from purely physical to "Phygital"

---

## Success Criteria

- [x] Tapping a product opens its detail view with a "Check Stock" CTA button
- [x] Search filters products by name in real time
- [x] Empty state shows a friendly message with an icon
- [x] App does not crash when no products exist
- [x] Colorful, vibrant UI reflecting a traditional Indian market feel
- [x] Image compression before storing

---

## UI Color Palette

| Color | Hex | Usage |
|-------|-----|-------|
| Saffron | `#FF8C00` | Primary / App bar / Buttons |
| Turmeric Yellow | `#FFC107` | Accents / Highlights |
| Earthy Green | `#2E7D32` | CTA buttons / Success |
| Cream | `#FFF8F0` | Background |
| Terracotta | `#D84315` | Alerts |

---

## License

This project is developed as part of the **MindMatrix VTU Internship Program** at MS Engineering College.

---

*Built with care for local artisans across India*
