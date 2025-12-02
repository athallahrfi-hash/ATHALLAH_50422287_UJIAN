package models;

public class Siswa {
    private String nis;
    private String nama;
    private String kelas;
    private String alamat;
    private String jenisKelamin;
    
    public Siswa() {}
    
    public Siswa(String nis, String nama, String kelas, String alamat, String jenisKelamin) {
        this.nis = nis;
        this.nama = nama;
        this.kelas = kelas;
        this.alamat = alamat;
        this.jenisKelamin = jenisKelamin;
    }
    
    // Getters and Setters
    public String getNis() { return nis; }
    public void setNis(String nis) { this.nis = nis; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getKelas() { return kelas; }
    public void setKelas(String kelas) { this.kelas = kelas; }
    
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    
    public String getJenisKelamin() { return jenisKelamin; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }
}