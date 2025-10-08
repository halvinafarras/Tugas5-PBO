package NilaiMahasiswa;

public class Mahasiswa {

    private String npm;
    private String nama;
    private double absen, tugas, uts, uas, rata;
    private String grade;
    private String keterangan;

    public void setData(String npm, String nama, double absen, double tugas, double uts, double uas) {
        this.npm = npm;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public void hitungNilai() {
        rata = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);

        if (rata >= 76 && rata <= 100) {
            grade = "A";
            keterangan = "ISTIMEWA";
        } else if (rata >= 66) {
            grade = "B";
            keterangan = "BAIK";
        } else if (rata >= 56) {
            grade = "C";
            keterangan = "CUKUP";
        } else if (rata >= 46) {
            grade = "D";
            keterangan = "KURANG";
        } else {
            grade = "E";
            keterangan = "KURANG SEKALI";
        }
    }

    public void tampilData() {
        System.out.println("\n==============================");
        System.out.println("NPM Mahasiswa   : " + npm);
        System.out.println("Nama Mahasiswa  : " + nama);
        System.out.println("Nilai Rata-rata : " + rata);
        System.out.println("Grade           : " + grade);
        System.out.println("Keterangan      : " + keterangan);
    }
}
