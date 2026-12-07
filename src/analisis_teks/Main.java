package analisis_teks;

public class Main {
    public static void main(String[] args) {
        String text = "Belajar Java";
        String tanpaSpasi = text.replace(" ", "");
        String[] kata = text.trim().split("\\s+");

        int jumlahKonsonan = 0;
        int jumlahVokal = 0;

        for (char c : tanpaSpasi.toCharArray()) {
            if (Character.isLetter(c)) {
                char lower = Character.toLowerCase(c);
                if (lower == 'a' || lower == 'i' || lower == 'u' || lower == 'e' || lower == 'o') {
                    jumlahVokal++;
                } else {
                    jumlahKonsonan++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            sb.append(text.charAt(i));
        }
        String terbalik = sb.toString();

        System.out.println("Kalimat : " + text);
        System.out.println("Jumlah karakter : " + text.length());
        System.out.println("Tanpa spasi : " + tanpaSpasi.length());
        System.out.println("Jumlah Vokal : " + jumlahVokal);
        System.out.println("Jumlah Konsonan : " + jumlahKonsonan);
        System.out.println("Jumlah Kata : " + kata.length);
        System.out.println("Reverse : " + terbalik);
    }
}