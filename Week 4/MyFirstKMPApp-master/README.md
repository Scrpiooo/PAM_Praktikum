# Profile App

## Identitas
Nama: Fadilla Andia Putri  
NIM: 124140136

## Deskripsi
Profile App merupakan aplikasi profil sederhana yang dikembangkan menggunakan Kotlin Multiplatform dan Jetpack Compose. Aplikasi ini menerapkan konsep ViewModel, UiState, state hoisting, serta pengelolaan tema terang dan gelap.

## Fitur
- Menampilkan informasi profil berupa foto, nama, jurusan, email, nomor telepon, dan lokasi.
- Menampilkan informasi tambahan berupa NIM melalui tombol Show More.
- Mengedit informasi profil melalui form Edit Profile.
- Mengelola state aplikasi menggunakan `ProfileUiState`.
- Mengelola perubahan data dan tampilan menggunakan `ProfileViewModel`.
- Menerapkan state hoisting pada form edit profil.
- Mengubah tampilan aplikasi antara Light Mode dan Dark Mode.
- Mendukung scroll agar seluruh konten dapat diakses.

## Cara Menjalankan
1. Buka project `Wekk 4` di Android Studio.
2. Tunggu Gradle selesai melakukan sync.
3. Pilih target Android atau Desktop.
4. Jalankan aplikasi dengan tombol Run.

## Struktur File Utama
- `App.kt` – Mengatur tampilan utama dan menghubungkan ViewModel.
- `ProfileCard.kt` – Menampilkan kartu profil dan fitur interaksi.
- `ProfileHeader.kt` – Menampilkan foto, nama, dan jurusan.
- `ProfileUiState.kt` – Menyimpan state aplikasi.
- `ProfileViewModel.kt` – Mengelola state dan perubahan data profil.
- `EditProfileForm.kt` – Menyediakan form untuk mengedit profil.

## Screenshot

### Mode Gelap
![Screenshot Mode Gelap](Mode-gelap.png)

### Edit Profile
![Screenshot Edit Profile](Edit-Profile.png)
