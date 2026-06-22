import java.util.*;
import java.io.*;

/**
 * Aplikasi Console - Pengelolaan Data Barang Toko Komputer
 * Entitas utama : BarangKomputer (Kode, Nama, Merek, Stock, Harga)
 *
 * Menu:
 * 1. Tambah Barang
 * 2. Tampilkan Semua Barang
 * 3. Ubah Barang
 * 4. Hapus Barang
 * 5. Cari Barang
 * 6. Simpan ke File
 * 0. Keluar
 */
public class tokokomputer {

    // ====================== ENTITAS BARANG KOMPUTER ======================
    static class BarangKomputer {
        private String kode;
        private String nama;
        private String merek;
        private int stock;
        private double harga;

        public BarangKomputer(String kode, String nama, String merek, int stock, double harga) {
            this.kode = kode;
            this.nama = nama;
            this.merek = merek;
            this.stock = stock;
            this.harga = harga;
        }

        public String getKode()   { return kode; }
        public String getNama()   { return nama; }
        public String getMerek()  { return merek; }
        public int getStock()     { return stock; }
        public double getHarga()  { return harga; }

        public void setNama(String nama)    { this.nama = nama; }
        public void setMerek(String merek)  { this.merek = merek; }
        public void setStock(int stock)     { this.stock = stock; }
        public void setHarga(double harga)  { this.harga = harga; }
    }

    // ====================== VARIABEL GLOBAL ======================
    static ArrayList<BarangKomputer> data = new ArrayList<>();
    static Scanner in = new Scanner(System.in);
    static final String FILE_NAME = "data_barang_toko_komputer.txt";

    // ====================== MAIN ======================
    public static void main(String[] args) {
        muatData();

        int pilih;
        do {
            tampilkanMenu();
            pilih = inputInt("Pilih menu : ");
            switch (pilih) {
                case 1: tambah(); break;
                case 2: tampil(); break;
                case 3: ubah();   break;
                case 4: hapus();  break;
                case 5: cari();   break;
                case 6: simpan(); break;
                case 0: System.out.println("Terima kasih telah menggunakan aplikasi Toko Komputer."); break;
                default: System.out.println("Pilihan tidak valid, silakan ulangi.");
            }
            if (pilih != 0) {
                System.out.println();
            }
        } while (pilih != 0);

        in.close();
    }

    static void tampilkanMenu() {
        System.out.println("=========================================");
        System.out.println("=              TOKO KOMPUTER             =");
        System.out.println("=========================================");
        System.out.println("1. Tambah Barang");
        System.out.println("2. Tampilkan Semua Barang");
        System.out.println("3. Ubah Barang");
        System.out.println("4. Hapus Barang");
        System.out.println("5. Cari Barang");
        System.out.println("6. Simpan ke File");
        System.out.println("0. Keluar");
        System.out.println("=========================================");
    }

    // ====================== 1. TAMBAH ======================
    static void tambah() {
        System.out.println("--- Tambah Barang Komputer ---");

        System.out.print("Kode Barang : ");
        String kode = in.nextLine().trim().toUpperCase();
        if (kode.isEmpty()) {
            System.out.println("Kode barang tidak boleh kosong. Dibatalkan.");
            return;
        }
        if (cariByKode(kode) != null) {
            System.out.println("Kode barang sudah ada. Gunakan kode lain.");
            return;
        }

        System.out.print("Nama Barang : ");
        String nama = in.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("Nama barang tidak boleh kosong. Dibatalkan.");
            return;
        }

        System.out.print("Merek       : ");
        String merek = in.nextLine().trim();
        if (merek.isEmpty()) {
            System.out.println("Merek tidak boleh kosong. Dibatalkan.");
            return;
        }

        int stock = inputInt("Stock (unit) : ");
        if (stock < 0) {
            System.out.println("Stock tidak boleh negatif. Dibatalkan.");
            return;
        }

        double harga = inputDouble("Harga (Rp)  : ");
        if (harga < 0) {
            System.out.println("Harga tidak boleh negatif. Dibatalkan.");
            return;
        }

        BarangKomputer baru = new BarangKomputer(kode, nama, merek, stock, harga);
        data.add(baru);

        System.out.println("Barang berhasil ditambahkan!");
        System.out.printf("Kode: %s | Nama: %s | Merek: %s | Stock: %d | Harga: Rp%,.0f%n",
                baru.getKode(), baru.getNama(), baru.getMerek(), baru.getStock(), baru.getHarga());
    }

    // ====================== 2. TAMPIL ======================
    static void tampil() {
        System.out.println("--- Daftar Barang Toko Komputer ---");
        if (data.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }
        System.out.printf("%-10s %-25s %-15s %-8s %-15s%n",
                "Kode", "Nama Barang", "Merek", "Stock", "Harga");
        System.out.println("------------------------------------------------------------------------");
        for (BarangKomputer b : data) {
            System.out.printf("%-10s %-25s %-15s %-8d Rp%,.0f%n",
                    b.getKode(), b.getNama(), b.getMerek(), b.getStock(), b.getHarga());
        }
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Total barang terdaftar : " + data.size() + " item");
    }

    // ====================== 3. UBAH ======================
    static void ubah() {
        System.out.println("--- Ubah Barang Komputer ---");
        if (data.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        System.out.print("Masukkan Kode Barang yang akan diubah : ");
        String kode = in.nextLine().trim().toUpperCase();
        BarangKomputer target = cariByKode(kode);
        if (target == null) {
            System.out.println("Barang dengan kode \"" + kode + "\" tidak ditemukan.");
            return;
        }

        System.out.printf("Data saat ini -> Nama: %s | Merek: %s | Stock: %d | Harga: Rp%,.0f%n",
                target.getNama(), target.getMerek(), target.getStock(), target.getHarga());

        System.out.print("Nama baru (kosongkan jika tidak diubah) : ");
        String nama = in.nextLine().trim();
        if (!nama.isEmpty()) target.setNama(nama);

        System.out.print("Merek baru (kosongkan jika tidak diubah) : ");
        String merek = in.nextLine().trim();
        if (!merek.isEmpty()) target.setMerek(merek);

        System.out.print("Ubah stock? (y/n) : ");
        if (in.nextLine().trim().equalsIgnoreCase("y")) {
            int stockBaru = inputInt("Stock baru (unit) : ");
            if (stockBaru >= 0) target.setStock(stockBaru);
            else System.out.println("Stock tidak valid, tidak diubah.");
        }

        System.out.print("Ubah harga? (y/n) : ");
        if (in.nextLine().trim().equalsIgnoreCase("y")) {
            double hargaBaru = inputDouble("Harga baru (Rp) : ");
            if (hargaBaru >= 0) target.setHarga(hargaBaru);
            else System.out.println("Harga tidak valid, tidak diubah.");
        }

        System.out.println("Barang berhasil diperbarui!");
    }

    // ====================== 4. HAPUS ======================
    static void hapus() {
        System.out.println("--- Hapus Barang Komputer ---");
        if (data.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        System.out.print("Masukkan Kode Barang yang akan dihapus : ");
        String kode = in.nextLine().trim().toUpperCase();
        BarangKomputer target = cariByKode(kode);
        if (target == null) {
            System.out.println("Barang dengan kode \"" + kode + "\" tidak ditemukan.");
            return;
        }

        System.out.print("Yakin hapus barang \"" + target.getNama() + "\"? (y/n) : ");
        if (in.nextLine().trim().equalsIgnoreCase("y")) {
            data.remove(target);
            System.out.println("Barang berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    // ====================== 5. CARI ======================
    static void cari() {
        System.out.println("--- Cari Barang Komputer ---");
        if (data.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        System.out.println("Cari berdasarkan: 1. Kode   2. Nama   3. Merek");
        int opsi = inputInt("Pilih (1/2/3) : ");

        List<BarangKomputer> hasil = new ArrayList<>();
        switch (opsi) {
            case 1:
                System.out.print("Masukkan Kode Barang : ");
                String kode = in.nextLine().trim().toUpperCase();
                BarangKomputer b = cariByKode(kode);
                if (b != null) hasil.add(b);
                break;
            case 2:
                System.out.print("Masukkan nama (atau sebagian nama) barang : ");
                String kata = in.nextLine().trim().toLowerCase();
                for (BarangKomputer item : data)
                    if (item.getNama().toLowerCase().contains(kata)) hasil.add(item);
                break;
            case 3:
                System.out.print("Masukkan merek (atau sebagian merek) : ");
                String merek = in.nextLine().trim().toLowerCase();
                for (BarangKomputer item : data)
                    if (item.getMerek().toLowerCase().contains(merek)) hasil.add(item);
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }

        if (hasil.isEmpty()) {
            System.out.println("Data tidak ditemukan.");
        } else {
            System.out.printf("%-10s %-25s %-15s %-8s %-15s%n",
                    "Kode", "Nama Barang", "Merek", "Stock", "Harga");
            System.out.println("------------------------------------------------------------------------");
            for (BarangKomputer item : hasil) {
                System.out.printf("%-10s %-25s %-15s %-8d Rp%,.0f%n",
                        item.getKode(), item.getNama(), item.getMerek(), item.getStock(), item.getHarga());
            }
        }
    }

    static BarangKomputer cariByKode(String kode) {
        for (BarangKomputer b : data)
            if (b.getKode().equalsIgnoreCase(kode)) return b;
        return null;
    }

    // ====================== 6. SIMPAN ======================
    static void simpan() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (BarangKomputer b : data) {
                pw.println(b.getKode() + ";" + b.getNama() + ";" + b.getMerek() + ";" +
                        b.getStock() + ";" + b.getHarga());
            }
            System.out.println("Data berhasil disimpan ke file \"" + FILE_NAME + "\".");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // ====================== MUAT DATA SAAT START ======================
    static void muatData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) continue;
                String[] bagian = baris.split(";");
                if (bagian.length < 5) continue;
                String kode  = bagian[0].trim();
                String nama  = bagian[1].trim();
                String merek = bagian[2].trim();
                int stock    = Integer.parseInt(bagian[3].trim());
                double harga = Double.parseDouble(bagian[4].trim());
                data.add(new BarangKomputer(kode, nama, merek, stock, harga));
            }
            System.out.println("Data berhasil dimuat dari file \"" + FILE_NAME + "\" (" + data.size() + " barang).");
        } catch (IOException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Format data pada file tidak valid, sebagian data mungkin tidak termuat.");
        }
    }

    // ====================== UTIL INPUT ======================
    static int inputInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            try { return Integer.parseInt(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Masukkan harus berupa angka bulat, coba lagi."); }
        }
    }

    static double inputDouble(String pesan) {
        while (true) {
            System.out.print(pesan);
            try { return Double.parseDouble(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Masukkan harus berupa angka, coba lagi."); }
        }
    }
}