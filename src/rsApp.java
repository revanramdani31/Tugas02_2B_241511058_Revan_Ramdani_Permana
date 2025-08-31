import java.util.Scanner;


class Pasien {
    private String nama;
    private int umur;

    public Pasien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setUmur(int umur) {
        this.umur = umur;
    }
}

class Poliklinik {
    private String namaPoli;

    public Poliklinik(String namaPoli) {
        this.namaPoli = namaPoli;
    }

    public String getNamaPoli() {
        return namaPoli;
    }
}


class Tiket {
    private static int nomorUrut = 1; // counter global
    private int nomorTiket;
    private Pasien pasien;
    private Poliklinik poliklinik;

    public Tiket(Pasien pasien, Poliklinik poliklinik) {
        this.nomorTiket = nomorUrut++;
        this.pasien = pasien;
        this.poliklinik = poliklinik;
    }

    public void cetakTiket() {
        System.out.println("\n=== TIKET RUMAH SAKIT ===");
        System.out.println("Nomor Tiket : " + nomorTiket);
        System.out.println("Nama Pasien : " + pasien.getNama());
        System.out.println("Umur        : " + pasien.getUmur());
        System.out.println("Poliklinik  : " + poliklinik.getNamaPoli());
        System.out.println("=========================");
    }
}

public class rsApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("--- Pendaftaran Pasien ---");

            System.out.print("Masukkan Nama Pasien: ");
            String nama = input.nextLine();

            System.out.print("Masukkan Umur Pasien: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.println("Pilih Poliklinik:");
            System.out.println("1. Poli Umum");
            System.out.println("2. Poli Gigi");
            System.out.println("3. Poli Anak");
            System.out.print("Masukkan pilihan (1/2/3): ");
            int pilihanPoli = input.nextInt();
            input.nextLine();

            Poliklinik poliklinikPilihan;

            if (pilihanPoli == 1) {
                poliklinikPilihan = new Poliklinik("Poli Umum");
            } else if (pilihanPoli == 2) {
                poliklinikPilihan = new Poliklinik("Poli Gigi");
            } else if (pilihanPoli == 3) {
                poliklinikPilihan = new Poliklinik("Poli Anak");
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                continue;
            }

            Pasien pasienBaru = new Pasien(nama, umur);
            Tiket tiketBaru = new Tiket(pasienBaru, poliklinikPilihan);


            tiketBaru.cetakTiket();

            System.out.print("\nApakah Anda ingin membuat tiket lagi? (y/t): ");
            String lagi = input.nextLine();
            if (lagi.equalsIgnoreCase("t")) {
                break;
            }
            System.out.println();
        }
        System.out.println("Terima kasih telah menggunakan aplikasi.");
        input.close();
    }
}