package com.mycompany.uts_prog2;

public class EntityMahasiswa {
    // Ini adalah entitas (atau disebut juga class) mahasiswa
    // Semua atribut (variabel) ditetapkan sebagai Global
    // Tujuannya agar bisa diakses dari semua fungsi
    
    private String nama;
    private String npm;
    private String semester; // Sengaja String karena tidak mempertimbangkan ganti semester
    private String prodi;

    // Tambahan:
    // sebelumnya aku menggunakan "private static" yang menyebabkan
    // semua objek yang telah muncul berubah semua nama nilai dari
    // variabel tersebut


    // Aku memilih menggunakan set di main class main
    public EntityMahasiswa() {}
    public EntityMahasiswa(String nm, String no, String smst, String prod) {
        nama = nm; npm = no; semester = smst; prodi = prod;}

    public void setNama(String nm) {this.nama = nm;}
    public void setNPM(String id) {this.npm = id;}
    public void setSemester(String smt) {this.semester = smt;}
    public void setProdi(String di) {this.prodi = di;}
    
    public String getNama() {return this.nama;}
    public String getNPM() {return this.npm;}
    public String getSemester() {return this.semester;}
    public String getProdi() {return this.prodi;}

    public void TampilData() {
        System.out.println("   Nama     : " + nama);
        System.out.println("   npm      : " + npm);
        System.out.println("   semester : " + semester);
        System.out.println("   prodi    : " + prodi);
    }
}
