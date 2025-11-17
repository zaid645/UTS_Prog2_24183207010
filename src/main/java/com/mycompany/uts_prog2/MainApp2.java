package com.mycompany.uts_prog2;
import java.util.Scanner;

// MainApp2 sama seperti Main App
// Kegunaannya untuk menambah, menghapus, dan menampilkan data
// Aku membuat versi tambahan karena yang sebelumnya mengandung
// beberapa hal yang tidak masuk dalam penjelasan materi kuliah
public class MainApp2 {
    // "mahasiswa_db" bisa dibilang sebagai tempat save data
    // objek yang dibuat akan disimpan di sana
    static EntityMahasiswa[] mahasiswa_db = new EntityMahasiswa[10];
    // Kemudian ada "DataCount" untuk menghitung jumlah data
    // Kegunaannya untuk menghitung ada berapa banyak data yang sudah dimasukkan
    // Berguna untuk mengetahui index ke berapa yang perlu diisikan ke "mahasiswa_db"
    static int DataCount                  = 0;
    // (Ini karena lenght mahasiswa_db sudah ditetapkan di size
    static Scanner input                  = new Scanner(System.in); // Untuk merekam input pengguna
    
    

    public static  void main(String[] args) {
        start();
    }
    
    private static  void start() {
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
        if (opsi_slct.equals("1")) {tambah_data();}
        else if (opsi_slct.equals("2")) {tampilkan_data();}
        else if (opsi_slct.equals("3")) {hapus_data();}
        else if (opsi_slct.equals("4")) {end_program();}
        else {
                System.out.println("INPUT TIDAK VALID");
                opsi();
                };
        
                
        if (opsi_slct.equals("4")) {return;}
        opsi();
    }
    
    private static void tambah_data(){
        // Jika data penuh, maka perlu hapus data
        if (DataCount == mahasiswa_db.length) {
            System.out.println("Data penuh");
            System.out.println("Hapus beberapa data");
            return;}
        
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
        
        EntityMahasiswa mhs = new EntityMahasiswa(nama, npm, smt, pro);
        mahasiswa_db[DataCount] = mhs;
        DataCount += 1;

        System.out.println("Input data berhasil");
    }
    
    private static void tampilkan_data(){
        // Kembali jika data kosong
        if (DataCount == 0) {System.out.println("Data Kosong"); return;}
        
        // Untuk tiap-tiap data (pada DataCount) maka akan panggil TampilData
        // Jika isi index saat ini sudah null maka loop langsung diakhiri
        for (int i = 0; i <= DataCount; i++) {
            if (mahasiswa_db[i] == null) {break;}
            mahasiswa_db[i].TampilData();}
    }
    
    private static void hapus_data() {
        // Kembali jika data kosong
        if (DataCount == 0) {System.out.println("Data Kosong"); return;}
        
        // Mencatat sampai index mana saja yang valid saat ini
        // Nantinya jika index tidak valid, maka akan kembali ke fungsi opsi
        // DataCount berguna untuk menghitung sampai index berapa yang valid
        String[] exist_idx = new String[DataCount];
        System.out.println("Data saat ini:");
        for (int i = 0; i <= DataCount; i++) {
            // Penggunaan loop akan memasukkan idx ke array exist_idx
            // Secara bersamaan menampilkan sebagian informasi dari objek
            if (mahasiswa_db[i] == null) {break;}
            exist_idx[i] = Integer.toString(i);
            System.out.println(i + ": " + mahasiswa_db[i].getNPM() + " " + mahasiswa_db[i].getNama());
        }
        
        // User memasukkan input
        // Kemudian dicek apakah input itu valid
        // Pengecekan dengan memastikan ada/tidak pada array exist_idx
        System.out.println("(Ketik index untuk dihapus}");
        String delete_idx      = input.nextLine();
        boolean is_input_valid = false;
        for (int i = 0; i < exist_idx.length; i++) {
            if (exist_idx[i].equals(delete_idx)) {
                is_input_valid = true;
                break;
            }
        }
        
        // Jika valid, maka akan menghapus data pada index yang dipilih
        if (is_input_valid == true) {
            mahasiswa_db[Integer.parseInt(delete_idx)] = new EntityMahasiswa();
            DataCount -= 1;
            System.out.println("Data berhasil dihapus");
        } else {System.out.println("Input tidak valid");}
    }
    
    private static void end_program() {
        // Mengakhiri program dan berhenti seluruhnya
        input.close();
        System.out.println("Program telah berakhir");
        System.out.println("Terima kasih ~");
    }
}
