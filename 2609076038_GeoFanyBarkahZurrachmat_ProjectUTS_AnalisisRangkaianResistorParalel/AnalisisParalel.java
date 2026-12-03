import java.util.Scanner;
/**
PROJECT UTS ALGORITMA DAN PEMROGRAMAN - TEKNIK ELEKTRO
Tema 4 : Analisis Rangkaian Resistor Paralel
Judul  : ParaCalc - Analisis Pembagi Arus dan Resistansi Ekuivalen Paralel
Fitur  : 1. Hitung resistansi ekuivalen dan pembagi arus
         2. Simulasi penambahan resistor baru
         3. Cari resistor tambahan untuk target resistansi
         4. Informasi program
         5. Keluar
 */

public class AnalisisParalel {

    //Konstanta
    static final int MIN_RESISTOR = 2;       // jumlah resistor minimum
    static final int MAX_RESISTOR = 10;      // jumlah resistor maksimum
    static final double BATAS_RENDAH = 10.0; // Req < 10 ohm   -> rendah
    static final double BATAS_TINGGI = 100.0;// Req > 100 ohm  -> tinggi

    static Scanner sc = new Scanner(System.in);

    //Data hasil perhitungan terakhir (dipakai menu 2 dan 3)
    static double[] resistor = new double[MAX_RESISTOR];
    static int jumlah = 0;
    static double tegangan = 0;
    static double batasArus = 0;
    static double reqTerakhir = 0;
    static boolean adaData = false;

    //FUNGSI INPUT DENGAN VALIDASI
    /**Membaca bilangan desimal. Mengulang sampai input berupa angka.*/
    static double bacaDouble(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Input harus berupa angka. Coba lagi.");
            }
        }
    }

    /**Membaca bilangan desimal yang harus lebih besar dari nol.*/
    static double bacaPositif(String pesan) {
        double nilai;
        do {
            nilai = bacaDouble(pesan);
            if (nilai <= 0) {
                System.out.println("  [ERROR] Nilai harus lebih besar dari 0 (tidak boleh nol/negatif).");
            }
        } while (nilai <= 0);
        return nilai;
    }

    /**Membaca bilangan bulat dalam rentang [min, max].*/
    static int bacaInt(String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan);
            String s = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n >= min && n <= max) {
                    return n;
                }
                System.out.println("  [ERROR] Nilai harus antara " + min + " dan " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Input harus berupa bilangan bulat.");
            }
        }
    }

    //FUNGSI PERHITUNGAN
    /**Menghitung Req = 1 / (1/R1 + 1/R2 + ... + 1/Rn).*/
    static double hitungReq(double[] r, int n) {
        double jumlahKonduktansi = 0;
        for (int i = 0; i < n; i++) {
            jumlahKonduktansi += 1.0 / r[i];
        }
        return 1.0 / jumlahKonduktansi;
    }

    /**Klasifikasi nilai resistansi ekuivalen.*/
    static String klasifikasiReq(double req) {
        if (req < BATAS_RENDAH) {
            return "RENDAH (arus mengalir besar)";
        } else if (req <= BATAS_TINGGI) {
            return "SEDANG";
        } else {
            return "TINGGI (arus mengalir kecil)";
        }
    }
    static void tunggu() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        sc.nextLine();
    }

    //MENU 1 : RESISTANSI EKUIVALEN DAN PEMBAGI ARUS
    static void menuHitung() {
        System.out.println("\n--- HITUNG RESISTANSI EKUIVALEN & PEMBAGI ARUS ---");
        jumlah = bacaInt("Jumlah resistor paralel (" + MIN_RESISTOR + "-" + MAX_RESISTOR + ") : ",
                MIN_RESISTOR, MAX_RESISTOR);

        for (int i = 0; i < jumlah; i++) {
            resistor[i] = bacaPositif("  Nilai R" + (i + 1) + " (ohm) : ");
        }
        tegangan = bacaPositif("Tegangan sumber (V)              : ");
        batasArus = bacaPositif("Batas arus aman tiap cabang (A) : ");

        reqTerakhir = hitungReq(resistor, jumlah);
        double iTotal = tegangan / reqTerakhir;   // Hukum Ohm
        double pTotal = tegangan * iTotal;        // P = V x I
        adaData = true;

        int idxMax = 0;
        int cabangBahaya = 0;

        System.out.println("\n==================== HASIL ANALISIS ====================");
        System.out.printf("%-8s %-12s %-12s %-12s %-10s%n",
                "Cabang", "R (ohm)", "I (A)", "P (W)", "Arus (%)");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < jumlah; i++) {
            double iCabang = tegangan / resistor[i];  //tegangan tiap cabang sama
            double pCabang = tegangan * iCabang;
            double persen = iCabang / iTotal * 100.0;
            System.out.printf("R%-7d %-12.2f %-12.4f %-12.4f %-10.2f%n",
                    i + 1, resistor[i], iCabang, pCabang, persen);

            if (iCabang > tegangan / resistor[idxMax]) {
                idxMax = i;
            }
            if (iCabang > batasArus) {
                cabangBahaya++;
            }
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("Resistansi ekuivalen (Req) : %.4f ohm%n", reqTerakhir);
        System.out.printf("Arus total (I total)       : %.4f A%n", iTotal);
        System.out.printf("Daya total (P total)       : %.4f W (%.6f kW)%n", pTotal, pTotal / 1000.0);
        System.out.println("Klasifikasi Req            : " + klasifikasiReq(reqTerakhir));
        System.out.printf("Cabang arus terbesar       : R%d (%.4f A)%n",
                idxMax + 1, tegangan / resistor[idxMax]);

        if (cabangBahaya == 0) {
            System.out.println("Status keamanan            : AMAN (semua cabang <= batas)");
        } else {
            System.out.println("Status keamanan            : BAHAYA, " + cabangBahaya
                    + " cabang melebihi batas " + batasArus + " A");
        }
        tunggu();
    }

    //MENU 2 : SIMULASI PENAMBAHAN RESISTOR
    static void menuSimulasi() {
        System.out.println("\n--- SIMULASI PENAMBAHAN RESISTOR PARALEL ---");
        if (!adaData) {
            System.out.println("[INFO] Belum ada data. Jalankan menu 1 terlebih dahulu.");
            tunggu();
            return;
        }
        if (jumlah >= MAX_RESISTOR) {
            System.out.println("[ERROR] Jumlah resistor sudah mencapai batas maksimum (" + MAX_RESISTOR + ").");
            tunggu();
            return;
        }

        double rBaru = bacaPositif("Nilai resistor yang ditambahkan (ohm) : ");

        double reqLama = reqTerakhir;
        double iLama = tegangan / reqLama;

        //Tambahkan ke array lalu hitung ulang
        resistor[jumlah] = rBaru;
        jumlah++;
        reqTerakhir = hitungReq(resistor, jumlah);
        double iBaru = tegangan / reqTerakhir;
        double selisihReq = reqLama - reqTerakhir;

        System.out.println("\n=========== PERBANDINGAN SEBELUM & SESUDAH ===========");
        System.out.printf("%-20s %-15s %-15s%n", "Besaran", "Sebelum", "Sesudah");
        System.out.printf("%-20s %-15.4f %-15.4f%n", "Req (ohm)", reqLama, reqTerakhir);
        System.out.printf("%-20s %-15.4f %-15.4f%n", "I total (A)", iLama, iBaru);
        System.out.printf("%-20s %-15.4f %-15.4f%n", "P total (W)", tegangan * iLama, tegangan * iBaru);
        System.out.printf("Penurunan Req : %.4f ohm%n", selisihReq);
        System.out.printf("Kenaikan arus : %.4f A%n", iBaru - iLama);

        if (reqTerakhir < reqLama) {
            System.out.println("Kesimpulan : Menambah resistor paralel SELALU menurunkan Req.");
        }
        if (iBaru > batasArus * jumlah) {
            System.out.println("Peringatan : Arus total melebihi kapasitas gabungan cabang!");
        }
        System.out.println("Resistor baru tersimpan sebagai R" + jumlah + ".");
        tunggu();
    }

  
    //MENU 3 : CARI RESISTOR TAMBAHAN UNTUK TARGET Req
    static void menuTarget() {
        System.out.println("\n--- CARI RESISTOR UNTUK TARGET RESISTANSI ---");
        if (!adaData) {
            System.out.println("[INFO] Belum ada data. Jalankan menu 1 terlebih dahulu.");
            tunggu();
            return;
        }
        System.out.printf("Req saat ini : %.4f ohm%n", reqTerakhir);
        double target = bacaPositif("Target Req yang diinginkan (ohm) : ");

        if (target >= reqTerakhir) {
            System.out.println("[ERROR] Target harus LEBIH KECIL dari Req saat ini.");
            System.out.println("        Resistor paralel hanya dapat menurunkan resistansi.");
        } else {
            //1/Rx = 1/Rtarget - 1/Req
            double rx = 1.0 / (1.0 / target - 1.0 / reqTerakhir);
            System.out.printf("Resistor yang harus dipasang paralel : %.4f ohm%n", rx);
            System.out.printf("Arus total pada target Req           : %.4f A%n", tegangan / target);
            System.out.println("Gunakan menu 2 untuk mensimulasikan penambahan ini.");
        }
        tunggu();
    }

    //MENU 4 : INFORMASI PROGRAM
    static void menuInfo() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama    : Analisis Pembagi Arus Resistor Paralel");
        System.out.println("Mata Kuliah : Algoritma Pemrograman (Teknik Elektro)");
        System.out.println("Rumus   : 1/Req = 1/R1 + 1/R2 + ... + 1/Rn");
        System.out.println("          I total = V / Req ; I cabang = V / Rn ; P = V x I");
        System.out.println("Batas   : " + MIN_RESISTOR + " - " + MAX_RESISTOR + " resistor");
        System.out.println("Klasifikasi Req : < " + BATAS_RENDAH + " ohm rendah, "
                + BATAS_RENDAH + "-" + BATAS_TINGGI + " ohm sedang, > "
                + BATAS_TINGGI + " ohm tinggi");
        tunggu();
    }

    //PROGRAM UTAMA
    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n====================================");
            System.out.println("RESISTOR PARALEL");
            System.out.println("====================================");
            System.out.println("1. Hitung Req dan pembagi arus");
            System.out.println("2. Simulasi tambah resistor");
            System.out.println("3. Cari resistor untuk target Req");
            System.out.println("4. Informasi program");
            System.out.println("5. Keluar");
            pilihan = bacaInt("Pilih menu: ", Integer.MIN_VALUE, Integer.MAX_VALUE);

            switch (pilihan) {
                case 1: menuHitung();   break;
                case 2: menuSimulasi(); break;
                case 3: menuTarget();   break;
                case 4: menuInfo();     break;
                case 5: System.out.println("\nTerima kasih. Program selesai."); break;
                default:
                    System.out.println("  [ERROR] Pilihan tidak valid! Pilih 1-5.");
            }
        } while (pilihan != 5);

        sc.close();
    }
}
