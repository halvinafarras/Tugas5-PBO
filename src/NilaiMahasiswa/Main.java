package NilaiMahasiswa;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        Mahasiswa mhs = new Mahasiswa();

        System.out.println("=== Nilai Akhir Mahasiswa ===");

        System.out.print("NPM Mahasiswa : ");
        String npm = sc.nextLine();

        System.out.print("Nama Mahasiswa : ");
        String nama = sc.nextLine();

        System.out.print("Nilai Absen (0-100) : ");
        double absen = sc.nextDouble();

        System.out.print("Nilai Tugas (0-100) : ");
        double tugas = sc.nextDouble();

        System.out.print("Nilai UTS (0-100) : ");
        double uts = sc.nextDouble();

        System.out.print("Nilai UAS (0-100) : ");
        double uas = sc.nextDouble();

        mhs.setData(npm, nama, absen, tugas, uts, uas);

        mhs.hitungNilai();
        mhs.tampilData();
    }
}

