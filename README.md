# 2609076038_GeoFanyBarkahZurrachmat_ProjectUTS_AnalisisRangkaianResistorParalel
**Project UTS Algoritma dan Pemrograman Teknik Elektro**

**Latar Belakang** 

Rangkaian resistor paralel adalah salah satu konfigurasi paling mendasar dalam Teknik Elektro. Pada rangkaian ini, setiap cabang mendapat tegangan yang sama dari sumber, sedangkan arus total terbagi ke setiap cabang sesuai nilai resistansinya. Prinsip ini dipakai pada instalasi listrik rumah, di mana banyak peralatan dipasang paralel pada tegangan yang sama, serta pada pembagi arus, jaringan beban LED, dan rangkaian proteksi.
Dalam praktik, perhitungan resistansi ekuivalen paralel lebih rawan salah dibanding rangkaian seri karena memakai kebalikan nilai resistor (1/R). Kesalahan umum adalah menjumlahkan nilai resistor langsung atau lupa membalik hasil akhir. Padahal Req (Resistansi Ekuivalen) paralel selalu lebih kecil dari resistor terkecil, sehingga setiap penambahan cabang menaikkan arus total. Bila arus ini tidak dihitung, kabel dan komponen berisiko kelebihan arus dan panas.
Program ini dibuat untuk membantu mahasiswa dan teknisi pemula menghitung Req, arus tiap cabang, daya tiap cabang, serta persentase pembagian arus. Program juga memeriksa apakah ada cabang yang melebihi batas arus aman. Dua fitur analisis tambahan membedakannya dari kalkulator paralel biasa: simulasi dampak penambahan resistor baru, dan pencarian nilai resistor tambahan untuk mencapai target Resistansi Ekuivalen tertentu.

**Algoritma Program Analisis Rangkaian Resistor Paralel**

Program: AnalisisParalel.java — Analisis Pembagi Arus dan Resistansi Ekuivalen Paralel
1.	Mulai.
2.	Deklarasikan konstanta: MIN_RESISTOR = 2, MAX_RESISTOR = 10, BATAS_RENDAH = 10.0, BATAS_TINGGI = 100.0.
3.	Inisialisasi data global: resistor[10], jumlah = 0, tegangan = 0, batasArus = 0, reqTerakhir = 0, adaData = false.
4.	Tampilkan menu utama (1. Hitung Req dan pembagi arus, 2. Simulasi tambah resistor, 3. Cari resistor untuk target Req, 4. Informasi program, 5. Keluar).
5.	Baca pilihan; ulangi sampai berupa bilangan bulat (jika tidak, tampilkan "[ERROR] Input harus berupa bilangan bulat.").
6.	Jika pilihan = 1, lanjut ke langkah 11. Jika tidak, lanjut ke langkah 7.
7.	Jika pilihan = 2, lanjut ke langkah 45. Jika tidak, lanjut ke langkah 8.
8.	Jika pilihan = 3, lanjut ke langkah 63. Jika tidak, lanjut ke langkah 9.
9.	Jika pilihan = 4, lanjut ke langkah 72. Jika tidak, lanjut ke langkah 10.
10.	Jika pilihan = 5, tampilkan "Terima kasih. Program selesai."; jika tidak, tampilkan "[ERROR] Pilihan tidak valid! Pilih 1-5.". Lanjut ke langkah 76.
11.	Tampilkan judul "HITUNG RESISTANSI EKUIVALEN & PEMBAGI ARUS".
12.	Baca jumlah resistor; ulangi sampai berupa bilangan bulat antara 2 dan 10 (jika tidak, tampilkan pesan error).
13.	Set i = 0.
14.	Jika i < jumlah, lanjut ke langkah 15. Jika tidak, lanjut ke langkah 18.
15.	Baca resistor[i]; ulangi sampai berupa angka lebih besar dari 0 (jika tidak, tampilkan pesan error).
16.	Set i = i + 1.
17.	Kembali ke langkah 14.
18.	Baca tegangan; ulangi sampai berupa angka lebih besar dari 0.
19.	Baca batasArus; ulangi sampai berupa angka lebih besar dari 0.
20.	Set jumlahKonduktansi = 0 dan i = 0.
21.	Jika i < jumlah, lanjut ke langkah 22. Jika tidak, lanjut ke langkah 25.
22.	Set jumlahKonduktansi = jumlahKonduktansi + 1 / resistor[i].
23.	Set i = i + 1.
24.	Kembali ke langkah 21.
25.	Hitung reqTerakhir = 1 / jumlahKonduktansi.
26.	Hitung iTotal = tegangan / reqTerakhir dan pTotal = tegangan × iTotal.
27.	Set adaData = true, idxMax = 0, dan cabangBahaya = 0.
28.	Tampilkan header tabel hasil analisis (Cabang, R, I, P, Arus %).
29.	Set i = 0.
30.	Jika i < jumlah, lanjut ke langkah 31. Jika tidak, lanjut ke langkah 37.
31.	Hitung iCabang = tegangan / resistor[i], pCabang = tegangan × iCabang, dan persen = iCabang / iTotal × 100.
32.	Tampilkan baris cabang R(i + 1): R, I, P, dan persen.
33.	Jika iCabang > tegangan / resistor[idxMax], set idxMax = i.
34.	Jika iCabang > batasArus, set cabangBahaya = cabangBahaya + 1.
35.	Set i = i + 1.
36.	Kembali ke langkah 30.
37.	Tampilkan Req (reqTerakhir), I total, dan P total (dalam W dan kW).
38.	Jika reqTerakhir < BATAS_RENDAH, set kls = "RENDAH (arus mengalir besar)" dan lanjut ke langkah 40. Jika tidak, lanjut ke langkah 39.
39.	Jika reqTerakhir ≤ BATAS_TINGGI, set kls = "SEDANG". Jika tidak, set kls = "TINGGI (arus mengalir kecil)".
40.	Tampilkan klasifikasi Req (kls).
41.	Tampilkan cabang arus terbesar R(idxMax + 1) beserta arusnya.
42.	Jika cabangBahaya = 0, tampilkan "Status keamanan: AMAN (semua cabang <= batas)" dan lanjut ke langkah 44. Jika tidak, lanjut ke langkah 43.
43.	Tampilkan "Status keamanan: BAHAYA" beserta jumlah cabangBahaya yang melebihi batasArus.
44.	Tampilkan "Tekan Enter untuk kembali ke menu utama..." dan tunggu Enter. Lanjut ke langkah 76.
45.	Tampilkan judul "SIMULASI PENAMBAHAN RESISTOR PARALEL".
46.	Jika adaData = false, tampilkan "[INFO] Belum ada data. Jalankan menu 1 terlebih dahulu." dan lanjut ke langkah 62. Jika tidak, lanjut ke langkah 47.
47.	Jika jumlah ≥ MAX_RESISTOR, tampilkan pesan error batas maksimum resistor (10) dan lanjut ke langkah 62. Jika tidak, lanjut ke langkah 48.
48.	Baca rBaru; ulangi sampai berupa angka lebih besar dari 0.
49.	Set reqLama = reqTerakhir dan iLama = tegangan / reqLama.
50.	Set resistor[jumlah] = rBaru, lalu jumlah = jumlah + 1.
51.	Set jumlahKonduktansi = 0 dan i = 0.
52.	Jika i < jumlah, lanjut ke langkah 53. Jika tidak, lanjut ke langkah 56.
53.	Set jumlahKonduktansi = jumlahKonduktansi + 1 / resistor[i].
54.	Set i = i + 1.
55.	Kembali ke langkah 52.
56.	Hitung reqTerakhir = 1 / jumlahKonduktansi.
57.	Hitung iBaru = tegangan / reqTerakhir dan selisihReq = reqLama − reqTerakhir.
58.	Tampilkan tabel perbandingan sebelum dan sesudah (Req, I total, P total), penurunan Req, dan kenaikan arus (iBaru − iLama).
59.	Jika reqTerakhir < reqLama, tampilkan kesimpulan bahwa menambah resistor paralel selalu menurunkan Req. Jika tidak, lewati.
60.	Jika iBaru > batasArus × jumlah, tampilkan peringatan arus total melebihi kapasitas gabungan cabang. Jika tidak, lewati.
61.	Tampilkan "Resistor baru tersimpan sebagai R(jumlah)."
62.	Tampilkan "Tekan Enter untuk kembali ke menu utama..." dan tunggu Enter. Lanjut ke langkah 76.
63.	Tampilkan judul "CARI RESISTOR UNTUK TARGET RESISTANSI".
64.	Jika adaData = false, tampilkan "[INFO] Belum ada data. Jalankan menu 1 terlebih dahulu." dan lanjut ke langkah 71. Jika tidak, lanjut ke langkah 65.
65.	Tampilkan Req saat ini (reqTerakhir).
66.	Baca target; ulangi sampai berupa angka lebih besar dari 0.
67.	Jika target ≥ reqTerakhir, tampilkan "[ERROR] Target harus LEBIH KECIL dari Req saat ini." dan "Resistor paralel hanya dapat menurunkan resistansi.", lalu lanjut ke langkah 71. Jika tidak, lanjut ke langkah 68.
68.	Hitung rx = 1 / (1 / target − 1 / reqTerakhir).
69.	Tampilkan rx sebagai resistor yang harus dipasang paralel.
70.	Tampilkan arus total pada target Req (tegangan / target) dan saran menggunakan menu 2.
71.	Tampilkan "Tekan Enter untuk kembali ke menu utama..." dan tunggu Enter. Lanjut ke langkah 76.
72.	Tampilkan judul "INFORMASI PROGRAM".
73.	Tampilkan nama program, mata kuliah, dan rumus (1/Req = 1/R1 + 1/R2 + ... + 1/Rn; I total = V / Req; I cabang = V / Rn; P = V × I).
74.	Tampilkan batas jumlah resistor (2 sampai 10) dan aturan klasifikasi Req (< 10 ohm rendah, 10 sampai 100 ohm sedang, > 100 ohm tinggi).
75.	Tampilkan "Tekan Enter untuk kembali ke menu utama..." dan tunggu Enter.
76.	Jika pilihan ≠ 5, kembali ke langkah 4. Jika tidak, lanjut ke langkah 77.
77.	Tutup Scanner (sc.close()).
78.	Selesai.

**Flowchart Program Analisis Rangkaian Resistor Paralel**

<img width="2849" height="3532" alt="Flowchart UTS Alpro" src="https://github.com/user-attachments/assets/301b628d-ffdc-4640-88c3-2aa2a4db2108" />
