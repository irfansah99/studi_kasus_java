package pengelolaan_nilai_mahasiswa;

public class Main {
    public static void main(String[] args) {
        int[] nilai = { 80, 75, 90, 65, 85, 95, 70, 88 };

        int max = nilai[0];
        int min = nilai[0];
        int lulus = 0;
        int remed = 0;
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
                lulus++;
            } else {
                remed++;
            }
        }

        System.out.println("Nilai Tertinggi : " + max);
        System.out.println("Nilai Terendah : " + min);
        System.out.println("Nilai Rata-Rata : " + jumlah / nilai.length);
        System.out.println("Lulus (>= 80)  : " + lulus);
        System.out.println("Remed (< 80)   : " + remed);
    }
}