package com.mycompany.uts_prog2;

import java.util.ArrayList; // Membuat tipe array yang bisa diubah
import java.util.Scanner;



public class MainApp {
    private static ArrayList<EntityMahasiswa> mahasiswa_db = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    // mahasiswa_db menggunakan ArrayList
    // kelebihan supaya ukuran fleksibel; array biasa berukuran tetap

    // input (scanner) juga aku masukkan sebagai global variabel
    // agar tidak membuat baru di setiap fungsi
    // dihilangkan saat program ditutup karena dipakai terus


    public static void main(String[] args) {
        start();
    }

    private static void start() {
        // Dijalankan saat awal; Aku lebih mudah saat ada di fungsi terpisah dari main
        System.out.println("=== PROGRAM DATA MAHASISWA ===.");
        System.out.println("Di sini kamu bisa membuat, mengubah, dan melihat data");
        opsi();
    }

    private static void opsi() {
        // Fungsi utama untuk mengarahkan pengguna
        // opsi 1 sampai 4; pengguna diarahkan ke fungsi tertentu tergantung pilihan
        // Jika pilihan tidak valid, kembali ke mari
        System.out.println("Apa yang ingin kamu lakukan?");
        System.out.println("1 --> Masukkan data.");
        System.out.println("2 --> Tampilkan data.");
        System.out.println("3 --> Hapus data.");
        System.out.println("4 --> Keluar Program");

        String opsi_slct = input.nextLine();
        
        // switch tidak diajarkan; aku mencari tahu sendiri
        // intinya seperti if namun tidak bisa untuk rentang angka seperti a > 12
        // dipilih dari pada if karena aku merasa lebih simpel dalam penulisan
        switch (opsi_slct) {
            case "1": input_data(); break;
            case "2": tampilkan_data(); break;
            case "3": hapus_data(); break;
            case "4": end_program(); break;
            default:
                System.out.println("Input: [" + opsi_slct + "] tidak valid");
                opsi(); break;}
    }

    private static void input_data() {
        // Pada fungsi ini pengguna bisa memasukkan data mahasiswa
        // Setelah selesai nanti dimasukkan ke mahasiswa_db
        System.out.println("Masukkan nama:");
        String nama = input.nextLine();
        System.out.println("Masukkan NPM:");
        String npm  = input.nextLine();
        System.out.println("Masukkan semester:");
        String smt  = input.nextLine();
        System.out.println("Masukkan prodi:");
        String pro  = input.nextLine();

        EntityMahasiswa mhs = new EntityMahasiswa();
        mhs.setNama(nama);
        mhs.setNPM(npm);
        mhs.setSemester(smt);
        mhs.setProdi(pro);
        mahasiswa_db.add(mhs);

        System.out.println("Input data berhasil");
        opsi();
    }

    private static void tampilkan_data() {
        // Menampilkan seluruh data yang ada saat ini
        // Tidak dilakukan jika data kosong
        if (mahasiswa_db.size() == 0) {System.out.println("Tidak ada data"); opsi();}

        for (int i = 0; i < mahasiswa_db.size(); i++) {
            System.out.println("=== Index: " + i);
            mahasiswa_db.get(i).TampilData();}
        opsi();
    }

    private static void hapus_data() {
        // Menghapus data yang ada
        // Penghapusan berdasarkan index angka yang diketik
        if (mahasiswa_db.size() == 0) {System.out.println("Tidak ada data"); opsi();}

        System.out.println("=== data saat ini ===");
        for (int i = 0; i < mahasiswa_db.size(); i++) {
            System.out.println(i + 
            ": " + 
            mahasiswa_db.get(i).getNama() + " " +
            mahasiswa_db.get(i).getNPM());}
        
        System.out.println("Pilih index untuk dihapus.");
        System.out.println("(ketik 'n' untuk batal)");
        String teks_idx = input.nextLine();
        int idx = 0;

        // "n" untuk batal
        // Dicek apakah input valid berupa angka
        if (teks_idx.equals("n")) {opsi(); return;}
        try {idx = Integer.parseInt(teks_idx);} catch (NumberFormatException e) {
            System.out.println("Input tidak valid");
            hapus_data();}
        
        mahasiswa_db.remove(idx);
        System.out.println("Mahasiswa dengan index [" + idx + "] berhasil dihapus");
        System.out.println("Data saat ini: ");
        for (int i = 0; i < mahasiswa_db.size(); i++) {
            System.out.println(i + ": " + mahasiswa_db.get(i).getNama());}
        opsi();
    }


    private static void end_program() {
        // Mengakhiri program dan berhenti seluruhnya
        input.close();
        System.out.println("Program telah berakhir");
        System.out.println("Terima kasih ~");
    }
}
