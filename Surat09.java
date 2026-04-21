public class Surat09 {
    String idSurat;
    String namaMahasiswa;
    String kelas;
    char jenisIzin; // S atau I
    int durasi;

    // Konstruktor kosong
    public Surat09() {
    }
    // Konstruktor berisi parameter
    public Surat09(String idSurat, String namaMahasiswa, String kelas, char jenisIzin, int durasi) {
        this.idSurat = idSurat;
        this.namaMahasiswa = namaMahasiswa;
        this.kelas = kelas;
        this.jenisIzin = jenisIzin;
        this.durasi = durasi;
    }
}