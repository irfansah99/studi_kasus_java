package pengelolaan_nilai_mahasiswa;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nilai = { 80, 75, 90, 65, 85, 95, 70, 88 };

        int max = nilai[0];
        int min = nilai[0];
        int[] nilailulus = new int[nilai.length];
        int idxlulus = 0;
        int[] nilairemed = new int[nilai.length];
        int idxremed = 0;
        int jumlah = 0;

        for (int num : nilai) {
            jumlah += num;

            if (num > max) {
                max = num;
            }

            if (num < min) {
                min = num;
            }

            if (num >= 80) {
                nilailulus[idxlulus++] = num;
            } else {
                nilairemed[idxremed++] = num;
            }
        }

        double rataRata = (double) jumlah / nilai.length;

        int[] lulusTerurut = Arrays.copyOf(nilailulus, idxlulus);
        int[] remedTerurut = Arrays.copyOf(nilairemed, idxremed);
        int[] nilaiTerurut = Arrays.copyOf(nilai, nilai.length);

        Arrays.sort(lulusTerurut);
        Arrays.sort(remedTerurut);
        Arrays.sort(nilaiTerurut);

        System.out.println("Daftar nilai awal  : " + Arrays.toString(nilai));
        System.out.println("Daftar nilai sort  : " + Arrays.toString(nilaiTerurut));
        System.out.println("Nilai Tertinggi    : " + max);
        System.out.println("Nilai Terendah     : " + min);
        System.out.println("Nilai Rata-Rata    : " + rataRata);
        System.out.println("Lulus (>= 80)      : " + idxlulus);
        System.out.println("Nilai Lulus        : " + Arrays.toString(lulusTerurut));
        System.out.println("Remedial (< 80)    : " + idxremed);
        System.out.println("Nilai Remedial     : " + Arrays.toString(remedTerurut));
    }
}