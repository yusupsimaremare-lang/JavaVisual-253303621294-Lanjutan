## TP19 — Character Manager Sprint #8 (v0.8: Event Handling)

> **Catatan Repository:** Fondasi **Character Manager v0.7** diambil dari repositori UTS kelompok (`character-manager-fx-kelompok-8`). Tugas individu **TP19 (Sprint #8)** dilanjutkan pada repositori terpisah ini melalui branch **`sprint-8`** tanpa mengubah riwayat `v0.7` di `main`.

### Tangkapan Layar Interaksi

| 1. Counter Nama Aktif | 2. Efek Hover Kartu |
| :---: | :---: |
| ![Counter nama aktif](Screenshot/tp19-1-counter.png) | ![Efek hover kartu](Screenshot/tp19-2-hover.png) |

| 3. Kartu Terpilih & Detail Status | 4. Filter Role Aktif (`n dari total`) |
| :---: | :---: |
| ![Kartu terpilih](Screenshot/tp19-3-selected.png) | ![Filter role aktif](Screenshot/tp19-4-filter.png) |

### Fitur Buatan Sendiri (Mini-Challenge #3) — Pesan Daftar Kosong

Ketika hasil daftar yang ditampilkan kosong (baik belum ada data maupun filter role belum memiliki karakter, misalnya `HEALER`), `refreshList()` menampilkan label `"Belum ada karakter"` di dalam `cardsBox`.

* **Event/Mekanisme:** Tidak membuat event baru sendiri; pembaruan dipicu dari alur event yang sudah ada (`handleFilter()`, `handleSave()`, `handleDelete()`, serta pemanggilan awal `setManager()`) melalui `refreshList()`.
* **Lapisan MVC:** Pemeriksaan kekosongan daftar (`visible.isEmpty()`) dan pembuatan `Label("Belum ada karakter")` berada di **Controller/View** karena hanya mengatur representasi tampilan ketika data kosong, sementara data sumbernya tetap diambil dari **Model** (`getAllCharacters()` atau `findByType()`).

### Peta Handler Aplikasi v0.8

| Event / Listener | Node | Cara Mendaftar | Method / Tujuan |
| :--- | :--- | :--- | :--- |
| `ActionEvent` | `saveButton` | FXML (`onAction="#handleSave"`) | `handleSave()` |
| `ActionEvent` | `nameField` | FXML (`onAction="#handleSave"`) | `handleSave()` |
| `ActionEvent` | Tombol `Reset` | FXML (`onAction="#handleReset"`) | `handleReset()` |
| `ActionEvent` | `deleteButton` | FXML (`onAction="#handleDelete"`) | `handleDelete()` |
| `ActionEvent` | `filterCombo` | FXML (`onAction="#handleFilter"`) | `handleFilter()` |
| `KeyEvent` (`KEY_PRESSED`) | `nameField` | FXML (`onKeyPressed="#handleNameKey"`) | `handleNameKey(KeyEvent)` |
| `ChangeListener<String>` | `nameField.textProperty()` | Kode (`addListener(...)`) | `onNameChanged(String)` |
| `MouseEvent` (`MOUSE_ENTERED`) | Setiap `Label` kartu | Kode (`setOnMouseEntered(...)`) | Ubah gaya ke `CARD_HOVER` (jika bukan `selectedCard`) |
| `MouseEvent` (`MOUSE_EXITED`) | Setiap `Label` kartu | Kode (`setOnMouseExited(...)`) | Kembalikan ke `CARD_NORMAL` (jika bukan `selectedCard`) |
| `MouseEvent` (`MOUSE_CLICKED`) | Setiap `Label` kartu | Kode (`setOnMouseClicked(...)`) | Klik tunggal: `selectCard()`; klik ganda kiri: salin nama ke `nameField` & fokus |

### Matriks Uji Event v0.8 (17 Kasus)

| # | Aksi | Hasil yang Diharapkan | Hasil Nyata | Konsep Event yang Diuji |
| :---: | :--- | :--- | :--- | :--- |
| 1 | Arahkan pointer ke kartu, lalu keluarkan | Warna abu gelap saat di atas kartu, kembali normal saat keluar | Sesuai | `MouseEvent` `ENTERED` / `EXITED` |
| 2 | Klik kartu `Arjuna` | Kartu ungu, tombol Hapus aktif, status `"Dipilih: Arjuna \| WARRIOR \| Lv. ..."` | Sesuai | `MouseEvent` `CLICKED` |
| 3 | Saat `Arjuna` terpilih, klik `Merlin` | `Arjuna` normal, `Merlin` ungu, status memuat `Merlin` | Sesuai | State `selectedCard` |
| 4 | Klik kartu terpilih sekali lagi | Pilihan batal, tombol Hapus nonaktif, status `"Total: X karakter \| Siap"` | Sesuai | Toggle pilihan |
| 5 | Hover di atas kartu yang terpilih | Warna tetap ungu (tidak tertimpa hover) | Sesuai | Guard `card != selectedCard` |
| 6 | Ketik `"Gan"` di kolom nama | Counter `"3/20"`, tombol Simpan aktif | Sesuai | `ChangeListener` |
| 7 | Hapus semua teks nama | Counter `"0/20"`, tombol Simpan nonaktif | Sesuai | `ChangeListener` |
| 8 | Isi `"Al"`, Simpan (error), lalu ketik satu huruf | Pesan dan border error hilang saat mengetik | Sesuai | Listener + `clearMessage()` |
| 9 | Isi form sebagian, tekan `Esc` | Nama kosong, role awal, level 1, counter `0/20`, pesan hilang | Sesuai | `KeyEvent` `KEY_PRESSED` |
| 10 | Nama kosong, tekan `Enter` di kolom nama | Muncul `"Nama wajib diisi"` meski tombol Simpan nonaktif | Sesuai | Validasi tetap di Controller |
| 11 | Pilih filter `MAGE` | Hanya `MAGE` tampil; header `"1 dari 3 karakter"`; status total tetap `3` | Sesuai | `ActionEvent` + `findByType()` |
| 12 | Filter `MAGE` aktif, simpan `"Gandalf"` role `WARRIOR` | Tersimpan, tidak tampil; header `"1 dari 4 karakter"` | Sesuai | `refreshList()` menghormati filter |
| 13 | Kembalikan filter ke `SEMUA` | Semua kartu termasuk `Gandalf` tampil | Sesuai | `visibleCharacters()` |
| 14 | *(Tambahan)* Klik ganda tombol kiri pada kartu `Merlin` | Nama `"Merlin"` tersalin ke `nameField`, fokus pindah ke akhir teks, kartu tetap ungu | Sesuai | `MouseEvent` `getClickCount() == 2` |
| 15 | *(Tambahan)* Pilih satu kartu lalu klik tombol `Hapus` | Kartu terhapus via `removeCharacter()`, muncul `"Dihapus: <Nama>"`, total & rata-rata level turun | Sesuai | `ActionEvent` + Model `removeCharacter()` |
| 16 | *(Tambahan)* Pilih filter role kosong (mis. `HEALER`) | Area daftar menampilkan `"Belum ada karakter"` dan header `"0 dari X karakter"` | Sesuai | Mini-Challenge #3 (`visible.isEmpty()`) |
| 17 | *(Tambahan)* Tidak ada kartu terpilih (atau batal pilih) | Tombol `Hapus` nonaktif (`disable = true`) | Sesuai | Sinkronisasi state seleksi |

### Ringkasan Regresi v0.7 (10 Kasus Validasi & Model)

Package `model` (`Character.java`, `CharacterType.java`, `CharacterManager.java`) tidak diubah pada v0.8 (`diff` terhadap v0.7 kosong).

| # | Kasus Uji Regresi v0.7 | Hasil yang Diharapkan | Status |
| :---: | :--- | :--- | :---: |
| 1 | Nama kosong lalu tekan `Enter` | `"Nama wajib diisi"` | Lulus |
| 2 | Nama terlalu pendek (mis. `"Al"`) | `"Nama harus 3-20 karakter"` | Lulus |
| 3 | Nama lebih dari 20 karakter | `"Nama harus 3-20 karakter"` | Lulus |
| 4 | Nama berisi angka/simbol (mis. `"Arjuna1"`) | `"Nama hanya huruf dan spasi"` | Lulus |
| 5 | Nama duplikat beda huruf kapital (mis. `"arjuna"`) | `"Nama sudah dipakai"` | Lulus |
| 6 | Level diisi bukan angka (mis. `"abc"`) | `"Level harus berupa angka"` | Lulus |
| 7 | Level di luar rentang 1–99 (mis. `0` atau `100`) | Ditolak Model (`IllegalArgumentException`) | Lulus |
| 8 | Role `MAGE` dengan level > 60 (mis. `65`) | Ditolak Model (`IllegalArgumentException`) | Lulus |
| 9 | Tambah karakter ke-16 (batas maks. 15) | `"Daftar penuh (maksimal 15 karakter)"` | Lulus |
| 10 | Input valid (mis. `Arjuna`, `WARRIOR`, `5`) | `"Tersimpan: Arjuna"`, kartu tampil, rata-rata level diperbarui | Lulus |

### Analisis Event Handling (Bagian D)

* Google Docs: [JavaVisual_TP19_253303621294_Yusup Aritonang](https://docs.google.com/document/d/1NnXQSXsaaNFFM-fYsDtplizlRIFd5OKE/edit?usp=sharing&ouid=117130834806065707688&rtpof=true&sd=true)