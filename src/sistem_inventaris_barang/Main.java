package sistem_inventaris_barang;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> stok = new HashMap<>(Map.of(
                "Laptop", 10,
                "Mouse", 25,
                "Keyboard", 15,
                "Monitor", 8,
                "Headset", 20));

        String barangMax = null;
        int stokMax = Integer.MIN_VALUE;
        String barangMin = null;
        int stokMin = Integer.MAX_VALUE;
        int totalStok = 0;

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
}