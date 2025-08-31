import java.util.Scanner;

class Makanan{
    private String nama;
    private int harga;

    public Makanan(String nama,int harga){
        this.nama = nama;
        this.harga= harga;
    }

    public String getNama(){
        return nama;
    }
    public int getHarga() {
        return harga;
    }
    public void setHarga(int harga) {
        this.harga = harga;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
}

class Minuman{
    private String nama;
    private int harga;

    public Minuman(String nama,int harga){
        this.nama = nama;
        this.harga = harga;
    }
    public String getNama(){
        return nama;
    }
    public int getHarga(){
        return harga;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setHarga(int harga) {
        this.harga = harga;
    }
}

class Struk {
    private Makanan[] daftarMakanan;
    private int[] jumlahMakanan;
    private Minuman[] daftarMinuman;
    private int[] jumlahMinuman;
    private int total;
    private int indexMakanan;
    private int indexMinuman;

    public Struk(int kapasitas) {
        daftarMakanan = new Makanan[kapasitas];
        jumlahMakanan = new int[kapasitas];
        daftarMinuman = new Minuman[kapasitas];
        jumlahMinuman = new int[kapasitas];
        total = 0;
        indexMakanan = 0;
        indexMinuman = 0;
    }

    public void tambahMakanan(Makanan nama, int kuantiti) {
        daftarMakanan[indexMakanan] = nama;
        jumlahMakanan[indexMakanan] = kuantiti;
        total += nama.getHarga() * kuantiti;
        indexMakanan++;
    }

    public void tambahMinuman(Minuman nama, int kuantiti) {
        daftarMinuman[indexMinuman] = nama;
        jumlahMinuman[indexMinuman] = kuantiti;
        total += nama.getHarga() * kuantiti;
        indexMinuman++;
    }

    public void cetakStruk() {
        System.out.println("===== STRUK PEMBAYARAN =====");
        for (int i = 0; i < indexMakanan; i++) {
            System.out.println("[Makanan] " + daftarMakanan[i].getNama() + " x" + jumlahMakanan[i] +
                    " = Rp" + (daftarMakanan[i].getHarga() * jumlahMakanan[i]));
        }
        for (int i = 0; i < indexMinuman; i++) {
            System.out.println("[Minuman] " + daftarMinuman[i].getNama() + " x" + jumlahMinuman[i] +
                    " = Rp" + (daftarMinuman[i].getHarga() * jumlahMinuman[i]));
        }
        System.out.println("----------------------------");
        System.out.println("TOTAL : Rp" + total);
        System.out.println("============================");
    }
}


public class kantinApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Makanan[] daftarMakanan = {
                new Makanan("Nasi Goreng", 15000),
                new Makanan("Mie Ayam", 12000)
        };

        Minuman[] daftarMinuman = {
                new Minuman("Es Teh", 5000),
                new Minuman("Es Jeruk", 7000)
        };

        Struk struk = new Struk(20);

        boolean lanjut = true;
        while (lanjut) {
            System.out.println("=== MENU KANTIN ===");
            System.out.println("-- Makanan --");
            for (int i = 0; i < daftarMakanan.length; i++) {
                System.out.println((i + 1) + ". " + daftarMakanan[i].getNama() +
                        " - Rp" + daftarMakanan[i].getHarga());
            }
            System.out.println("-- Minuman --");
            for (int i = 0; i < daftarMinuman.length; i++) {
                System.out.println((i + 1 + daftarMakanan.length) + ". " +
                        daftarMinuman[i].getNama() +
                        " - Rp" + daftarMinuman[i].getHarga());
            }

            while (true) {
                System.out.print("Masukan list pembelian (0 untuk selesai): ");
                int pilihan = sc.nextInt();

                if (pilihan == 0) break;

                System.out.print("Jumlah: ");
                int kuantiti = sc.nextInt();

                if (pilihan >= 1 && pilihan <= daftarMakanan.length) {
                    struk.tambahMakanan(daftarMakanan[pilihan - 1], kuantiti);
                }
                else if (pilihan > daftarMakanan.length &&
                        pilihan <= daftarMakanan.length + daftarMinuman.length) {
                    int idx = pilihan - daftarMakanan.length - 1;
                    struk.tambahMinuman(daftarMinuman[idx], kuantiti);
                } else {
                    System.out.println("Menu tidak tersedia!");
                }
            }

            struk.cetakStruk();

            System.out.print("Buat Struk lagi? (y/n): ");
            String jawab = sc.next();

            if (jawab.equalsIgnoreCase("n")) {
                lanjut = false;
            }
        }

    }
}