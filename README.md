<p align="center">
  <a href="https://developer.android.com" target="_blank">
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/android/android-original-wordmark.svg" alt="Android Logo" width="140" height="140"/>
  </a>
  &nbsp;&nbsp;&nbsp;&nbsp;
  <a href="https://kotlinlang.org" target="_blank">
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/kotlin/kotlin-original.svg" alt="Kotlin Logo" width="120" height="120"/>
  </a>
</p>

<h1 align="center">StoryApp - Dicoding / Bangkit Submission</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
  <img src="https://img.shields.io/badge/Paging3-Supported-blue?style=for-the-badge" alt="Paging 3" />
  <img src="https://img.shields.io/badge/Google%20Maps-API-red?style=for-the-badge&logo=googlemaps&logoColor=white" alt="Google Maps" />
</p>

---

## 📖 About Project

**StoryApp** adalah aplikasi Android native yang memungkinkan pengguna untuk membagikan cerita (*story*) berupa foto, deskripsi, dan lokasi secara *real-time*. Project ini dibangun sebagai syarat kelulusan Submission Akhir pada program **Bangkit Academy / Dicoding Academy**.

---

## 🚀 Features & Submission Criteria

### 1. 🔑 Authentication & Session Management
- **Register & Login**: Autentikasi pengguna menggunakan REST API.
- **Session Persistence**: Menyimpan token login secara aman menggunakan **DataStore Preferences**.
- **Logout**: Konfirmasi keluar akun dengan penghapusan token.

### 2. 📜 Feed Story & Paging 3
- **Infinite Scrolling**: Menampilkan daftar cerita secara efisien menggunakan **Paging 3 DataAdapter**.
- **RemoteMediator**: Pengelolaan caching dan pengambilan data berhalaman dari network.
- **Detail Story**: Menampilkan informasi lengkap cerita beserta gambar resolusi tinggi.

### 3. 📸 Add Story with Optional GPS Location
- **Upload Image**: Mengunggah foto baru dari kamera atau galeri beserta deskripsi.
- **GPS Location Tag**: Opsi untuk menyertakan lokasi (*Latitude & Longitude*) saat ini menggunakan Fused Location Provider.

### 4. 🗺️ Google Maps Integration
- **Story Map Marker**: Menampilkan halaman peta khusus (`MapsActivity`) yang berisi penanda lokasi dari semua cerita yang memiliki koordinat (`location = 1`).
- **Interactive Camera**: Mengatur tampilan kamera peta agar otomatis mencakup seluruh marker cerita (*LatLngBounds*).

### 5. 🧪 Testing & Quality Assurance
- **Unit Testing**: Pengujian ViewModel (`MainViewModelTest`) untuk verifikasi alur Paging 3:
  - Memastikan data cerita berhasil dimuat dan tidak null.
  - Memastikan jumlah data dan item pertama sesuai.
  - Memastikan kondisi ketika tidak ada data cerita (kosong).
- **UI Testing & Idling Resource**: Pengujian antarmuka menggunakan Espresso untuk skenario Login, Logout, atau Tambah Cerita.

---

## 🛠️ Tech Stack & Architecture

- **Language**: [Kotlin](https://kotlinlang.org/)
- **Architecture**: Android Architecture Components (MVVM)
- **UI**: ViewBinding, RecyclerView, PagingDataAdapter, Custom View
- **Asynchronous & Lifecycle**: LiveData, ViewModel, Coroutines, Flow
- **Networking**: Retrofit2, OkHttp3 Logging Interceptor, Glide
- **Maps & Location**: Google Maps SDK, Fused Location Provider Client
- **Storage**: DataStore Preferences, Room Database (RemoteMediator)
- **Testing**: JUnit4, Mockito, Espresso, IdlingResource

---

## ✒️ Author

* **Raihan Valentino** - *Bangkit Academy Participant*
