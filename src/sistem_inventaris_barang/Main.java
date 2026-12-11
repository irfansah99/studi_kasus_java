package sistem_inventaris_barang;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> stok = new HashMap<>(Map.of(
                "Laptop", 10,
                "Mouse", 25,
                "Keyboard", 15,
                "Monitor", 8,
                "Headset", 20));
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Cek Info Inventaris");
            System.out.println("2. Cari Barang Berdasar Nama Barang");
            System.out.println("3. Tambah Barang");
            System.out.println("4. Hapus Barang");
            System.out.println("5. Selesai");
            System.out.print("Masukkan No Perintah: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    tampilkanInfo(stok);
                    break;
                case "2": {
                    System.out.print("Masukan Nama Barang: ");
                    String nama = scanner.nextLine().trim();
                    HasilCari hasil = cariBarang(stok, nama);
                    if (hasil.ditemukan()) {
                        System.out.println(hasil.nama() + " : " + hasil.jumlah());
                    } else {
                        System.out.println("[Barang " + nama + " tidak tersedia di inventaris]");
                    }
                    break;
                }
                case "3": {
                    System.out.print("Masukan Nama Barang dan Jumlah dengan format [ nama barang , jumlah ]: ");
                    String barang = scanner.nextLine().trim();
                    String[] kata = barang.split(",\\s*");

                    if (kata.length != 2) {
                        System.out.println("Format salah. Gunakan format: nama barang , jumlah");
                        break;
                    }

                    String nama = kata[0].trim();
                    String rawJumlah = kata[1].trim();

                    if (nama.isEmpty()) {
                        System.out.println("Nama barang tidak boleh kosong.");
                        break;
                    }

                    int jumlah;
                    try {
                        jumlah = Integer.parseInt(rawJumlah);
                    } catch (NumberFormatException e) {
                        System.out.println("Jumlah harus berupa angka bulat yang valid.");
                        break;
                    }

                    HasilCari hasil = cariBarang(stok, nama);
                    if (hasil.ditemukan()) {
                        stok.put(hasil.nama(), jumlah);
                        System.out.println("Barang dengan nama : " + hasil.nama()
                                + " berhasil diperbarui dengan jumlah : " + jumlah);
                    } else {
                        stok.put(nama, jumlah);
                        System.out.println(
                                "Barang dengan nama : " + nama + " berhasil ditambah dengan jumlah : " + jumlah);
                    }
                    break;
                }
                case "4": {
                    System.out.print("Masukan Nama Barang: ");
                    String nama = scanner.nextLine().trim();
                    HasilCari hasil = cariBarang(stok, nama);
                    if (hasil.ditemukan()) {
                        stok.remove(hasil.nama());
                        System.out.println("Barang dengan nama : " + hasil.nama() + " Berhasil dihapus");
                    } else {
                        System.out.println("[Barang " + nama + " tidak tersedia di inventaris]");
                    }
                    break;
                }
                case "5":
                    System.out.println("Program selesai.");
                    return;
                default:
                    System.out.println("Perintah tidak dikenal, silakan pilih 1-5.");
                    break;

            }
            System.out.println("Ingin melakukan perintah lain?");
            System.out.println("1. Lanjut");
            System.out.println("2. Selesai");
            System.out.print("Pilih (1/2): ");
            String pilihan = scanner.nextLine().trim();

            if ("2".equals(pilihan)) {
                System.out.println("\nTerima kasih telah menggunakan program inventaris. Sampai jumpa!");
                return;
            } else if (!"1".equals(pilihan)) {
                System.out.println("Pilihan tidak dikenali, otomatis melanjutkan kembali...");
            }
        }
    }

    private static void tampilkanInfo(Map<String, Integer> stok) {
        String barangMax = null;
        int stokMax = Integer.MIN_VALUE;
        String barangMin = null;
        int stokMin = Integer.MAX_VALUE;
        int totalStok = 0;
        System.out.println("Daftar Barang yang tersedia");
        for (Map.Entry<String, Integer> entry : stok.entrySet()) {
            String barang = entry.getKey();
            int jumlah = entry.getValue();

            System.out.println(barang + " = " + jumlah);
            totalStok += jumlah;

            if (jumlah > stokMax) {
                stokMax = jumlah;
                barangMax = barang;
            }
            if (jumlah < stokMin) {
                stokMin = jumlah;
                barangMin = barang;
            }
        }

        if (barangMax != null && barangMin != null) {
            System.out.println("Stok tertinggi: " + barangMax + " = " + stokMax);
            System.out.println("Stok terendah : " + barangMin + " = " + stokMin);
        }
        System.out.println("Total Stok Barang : " + totalStok);
    }

    record HasilCari(boolean ditemukan, String nama, int jumlah) {
    }

    private static HasilCari cariBarang(Map<String, Integer> stok, String nama) {
        if (stok == null || nama == null) {
            return new HasilCari(false, null, 0);
        }
        for (Map.Entry<String, Integer> entry : stok.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(nama)) {
                return new HasilCari(true, entry.getKey(), entry.getValue());
            }
        }
        return new HasilCari(false, null, 0);
    }
}