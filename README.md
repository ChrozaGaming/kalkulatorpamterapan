<h1 align="center">📱 Kalkulator PAM Terapan — Jetpack Compose (Kotlin)</h1>

<p align="center">
  Aplikasi kalkulator sederhana (tambah • kurang • kali • bagi) dengan <b>Jetpack Compose</b> & <b>Material 3</b>.
  <br/>
  Dibuat untuk penugasan mata kuliah <b>Pengembangan Aplikasi Mobile (A)</b>.
</p>

<p align="center">
  <a href="https://kotlinlang.org/"><img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-1.9%2B-A97BFF?logo=kotlin&logoColor=white"></a>
  <a><img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-%F0%9F%8C%BF-1abc9c"></a>
  <a><img alt="Material 3" src="https://img.shields.io/badge/Material%203-Design-2962FF?logo=materialdesign&logoColor=white"></a>
  <a><img alt="minSdk" src="https://img.shields.io/badge/minSdk-24-795548"></a>
  <a><img alt="targetSdk" src="https://img.shields.io/badge/targetSdk-36-009688"></a>
  <a href="#lisensi"><img alt="License" src="https://img.shields.io/badge/License-MIT-2ecc71"></a>
</p>

---

## 🧑‍🎓 Identitas Mahasiswa

- **Nama**: Hilmy Raihan Alkindy  
- **NIM**: 235150707111042  
- **Prodi**: Teknologi Informasi  
- **Mata Kuliah**: Pengembangan Aplikasi Mobile (A)



## ✨ Fitur

- Operasi aritmetika dasar: **+** • **−** • **×** • **÷**  
- Tombol **C (Clear)**, **⌫ (Backspace)**, **. (Desimal)**  
- Penanganan **bagi 0** → tampil **Error**  
- UI **Material 3**, layout tombol grid responsif  
- State berbasis **Compose** → tampilan reaktif & ringkas

> [!NOTE]
> Kode menggunakan **penamaan variabel & fungsi berbahasa Indonesia** agar mudah dibaca dan konsisten untuk kelas/penugasan lokal.

---

## 🖼️ Cuplikan UI

<img width="262" height="583" alt="Screenshot 2025-09-16 at 19 17 54" src="https://github.com/user-attachments/assets/175823a9-5108-4674-a545-1c1821ef67f2" />


---

## 🧰 Teknologi & Versi

- **Android Studio** (Giraffe atau lebih baru disarankan)  
- **Kotlin** 1.9+  
- **Jetpack Compose** + **Material 3**  
- **minSdk**: 24 • **compileSdk/targetSdk**: 36

---

## ▶️ Cara Menjalankan

1. **Clone/Download** proyek ini.  
2. Buka di **Android Studio** → biarkan **Gradle Sync** selesai.  
3. Pastikan `compileSdk`, `minSdk`, dan `targetSdk` sesuai (36 / 24 / 36).  
4. Jalankan di **emulator** atau **perangkat fisik** (API 24+).

> [!TIP]
> Jika ada error dependency Compose, update **Compose BOM** ke versi terbaru dan lakukan *Sync* ulang (lihat bagian berikut).

---

## 📦 Dependensi Gradle

Tambahkan (atau pastikan ada) dependensi berikut pada `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.10.01"))
    implementation("androidx.activity:activity-compose")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.runtime:runtime")
    // tooling untuk Preview (opsional)
    debugImplementation("androidx.compose.ui:ui-tooling")
}


## 🗂️ Struktur Proyek

