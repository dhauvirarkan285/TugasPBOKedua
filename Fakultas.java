/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PertemuanIITugasII;

/**
 *
 * @author RAISSA
 */
public class Fakultas extends PerguruanTinggi implements JalurMasuk, LokasiKampus, ProgramStudi {
    private final String namaFakultas;
    private final int jumlahMahasiswa;
    private final String prodi;

    Fakultas(String namaPT, String namaFakultas, int jumlahMahasiswa, String prodi) {
        super(namaPT);
        this.namaFakultas = namaFakultas;
        this.jumlahMahasiswa = jumlahMahasiswa;
        this.prodi = prodi;
    }

    public String getNamaFakultas() {
        return namaFakultas;
    }

    public String getProdi() {
        return prodi;
    }

    public int getJumlahMahasiswa() {
        return jumlahMahasiswa;
    }

    @Override
    void infoPT() {
        super.infoPT();
        System.out.println("Fakultas: " + this.getNamaFakultas());
        System.out.println("Program Studi: " + this.getProdi());
        System.out.println("Jumlah Mahasiswa: " + this.getJumlahMahasiswa());
        System.out.println("Lokasi Kampus I: " + kampus1());
        System.out.println("Lokasi Kampus II: " + kampus2());
    }

    // Implementasi ProgramStudi
    @Override
    public void tampilkanProdi() {
        System.out.println("Daftar Program Studi di " + this.getNamaFakultas());
        System.out.println("- " + this.getProdi());
    }

    @Override
    public void tambahProdi(String prodi) {
        System.out.println("Program Studi " + prodi + " berhasil ditambahkan.");
    }

    @Override
    public void hapusProdi(String prodi) {
        System.out.println("Program Studi " + prodi + " berhasil dihapus.");
    }

    // Implementasi LokasiKampus
    @Override
    public boolean kampus1() {
        return false; // bukan di Kampus I
    }

    @Override
    public boolean kampus2() {
        return true; // benar di Kampus II
    }

    // Implementasi JalurMasuk
    @Override
    public void jalurSNBP() {
        System.out.println("Jalur Masuk: SNBP");
    }

    @Override
    public void jalurSNBT() {
        System.out.println("Jalur Masuk: SNBT");
    }

    @Override
    public void jalurMandiriPrestasi() {
        System.out.println("Jalur Masuk: Mandiri Prestasi");
    }

    @Override
    public void jalurMandiriReguler() {
        System.out.println("Jalur Masuk: Mandiri Reguler");
    }

    public static void main(String[] args) {
        Fakultas fti = new Fakultas(
            "UIN Sunan Ampel Surabaya",
            "Fakultas Sains dan Teknologi",
            2500,
            "S1 Sistem Informasi"
        );

        // Info lengkap
        fti.infoPT();

        // Program Studi
        fti.tampilkanProdi();

        // Jalur Masuk yang dipilih sesuai realita (misalnya SNBT)
        fti.jalurSNBT();
    }
}
