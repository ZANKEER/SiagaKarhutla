# SiagaKarhutla

Aplikasi konsol berbasis Java untuk pengelolaan dan penanganan titik api kebakaran hutan dan lahan (karhutla) sebagai proyek UAS PjBL Struktur Data (tim 1 orang). Aplikasi ini mendukung **SDGs 13** (Penanganan Perubahan Iklim), **SDGs 15** (Ekosistem Daratan), dan **SDGs 3** (Kehidupan Sehat dan Sejahtera).

## Struktur Data yang Diimplementasikan (P09–P15)

Seluruh struktur data inti dibuat secara mandiri di dalam package `uas.siagakarhutla` tanpa menggunakan pustaka koleksi bawaan Java yang dilarang:

| Pertemuan | Struktur Data | Kelas / File | Penerapan dalam Aplikasi | 
| ----- | ----- | ----- | ----- | 
| **P09** | Rekursi | `PetaKarhutla.java`, `HotspotBST.java` | Perhitungan luas lahan terbakar (*flood fill* grid 5x5) dan hitung jumlah titik api per status secara rekursif. | 
| **P10** | Linked List | `HotspotLinkedList.java` | Menyimpan data master 20 titik api dari `hotspot.csv` sesuai urutan masuk. | 
| **P11** | Circular Linked List | `ReguCircularList.java` | Rotasi penugasan bergiliran untuk 3 regu pemadam (Alpha, Bravo, Charlie). | 
| **P12** | Stack (LIFO) | `UndoStack.java` | Mencatat riwayat perubahan status titik api untuk fitur pembatalan (*undo*). | 
| **P13** | Queue (FIFO) | `VerifikasiQueue.java` | Antrean verifikasi titik api dengan validasi duplikasi, *peek*, dan *re-queue*. | 
| **P14** | Binary Search Tree | `HotspotBST.java` | Pencarian cepat berdasarkan ID, laporan terurut (*inorder*), ID *min/max*, dan ekspor CSV terurut. | 
| **P15** | Graf Berbobot | `JaringanGraf.java` | Jaringan 8 simpul & 12 sisi: peta piramida, penelusuran BFS, rute tercepat Dijkstra, dan sumber air terdekat. | 

**Fitur Pengayaan (Tim 1 Orang):**

* Menyimpan kembali seluruh data titik api beserta status terbaru dan hasil perhitungan luas terbakar secara **terurut (`HS001`–`HS020`)** ke file `hotspot_updated.csv` menggunakan traversal *inorder* BST.

## Struktur Folder Penting

```
SiagaKarhutla-UAS/
├── src/
│   └── uas/
│       └── siagakarhutla/
│           ├── Main.java
│           ├── TitikApi.java
│           ├── HotspotLinkedList.java
│           ├── ReguCircularList.java
│           ├── UndoStack.java
│           ├── VerifikasiQueue.java
│           ├── HotspotBST.java
│           ├── PetaKarhutla.java
│           └── JaringanGraf.java
├── hotspot.csv
├── hotspot_updated.csv
└── README.md
```

## Cara Menjalankan di Apache NetBeans

1. Pastikan **Java 17** atau lebih baru dan **Apache NetBeans** sudah terinstal.
2. Clone atau unduh repositori ini, lalu buka/buat proyek Java baru dengan package `uas.siagakarhutla`.
3. Pastikan file `hotspot.csv` berada di folder utama (*root*) proyek (sejajar dengan folder `src`).
4. Buka dan jalankan file **`Main.java`** (`Shift + F6`).
5. Pada menu konsol, pilih **Menu 1** terlebih dahulu untuk memuat 20 data titik api dari `hotspot.csv`.

## Daftar Menu Aplikasi

1. **Muat Data Titik Api (CSV)** — Membaca 20 titik api acak dari `hotspot.csv` ke Linked List dan BST.
2. **Tampilkan Semua Titik Api** — Menampilkan seluruh data sesuai urutan masuk (Linked List).
3. **Antrean & Verifikasi Titik Api** — Memasukkan ID ke Queue, saran berbasis *confidence level*, verifikasi (`y`), atau tunda/*re-queue* (`n`).
4. **Tugaskan Regu Bergiliran** — Memutar giliran 3 regu pemadam (Circular Linked List).
5. **Cari Rute & Sumber Air Terdekat** — Menampilkan peta jaringan piramida, BFS, rute tercepat Dijkstra, dan sumber air terdekat.
6. **Hitung Luas Lahan Terbakar** — Menjalankan rekursi *flood fill* pada grid 5x5 sesuai `lokasiNode`.
7. **Laporan Terurut & Statistik Status** — Menampilkan laporan terurut (`HS001`–`HS020`), ID min/max, dan jumlah status.
8. **Batalkan Perubahan Status (Undo)** — Mengembalikan status perubahan terakhir menggunakan Stack.
9. **Simpan Data ke CSV** — Mengekspor data terurut dari BST ke `hotspot_updated.csv`.
0. **Keluar** — Mengakhiri program.

## Skenario Demo Singkat

1. Jalankan **Menu 1** untuk memuat 20 titik api, lalu cek **Menu 2** (data tampil acak).
2. Jalankan **Menu 3** untuk mengantrekan dan memverifikasi beberapa titik api (coba tunda titik dengan *confidence* < 80% untuk melihat fitur *re-queue*).
3. Jalankan **Menu 4** sebanyak 3–4 kali untuk memperlihatkan rotasi regu.
4. Jalankan **Menu 5** dengan input `Lahan_A` atau `Lahan_B` untuk melihat peta piramida, BFS, rute tercepat, dan sumber air terdekat.
5. Jalankan **Menu 6** dengan input `HS001` untuk menghitung luas lahan terbakar.
6. Jalankan **Menu 7** untuk melihat laporan terurut dan statistik status.
7. Jalankan **Menu 8** untuk membatalkan satu perubahan status (*undo*).
8. Jalankan **Menu 9** untuk menyimpan hasil terbaru ke `hotspot_updated.csv`.
