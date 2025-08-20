import java.util.Scanner;

public class KategoriNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai anda (0-100): ");
        int nilai = input.nextInt();
        String predikat = "";
        String kriteria = "";

        // Menentukan predikat dengan if-else
        if (nilai >= 96 && nilai <= 100) {
            predikat = "A";
        } else if (nilai >= 91 && nilai <= 95) {
            predikat = "A-";
        } else if (nilai >= 86 && nilai <= 90) {
            predikat = "B+";
        } else if (nilai >= 81 && nilai <= 85) {
            predikat = "B";
        } else if (nilai >= 75 && nilai <= 80) {
            predikat = "B-";
        } else if (nilai >= 70 && nilai <= 74) {
            predikat = "C+";
        } else if (nilai >= 65 && nilai <= 69) {
            predikat = "C";
        } else if (nilai >= 60 && nilai <= 64) {
            predikat = "C-";
        } else if (nilai >= 55 && nilai <= 59) {
            predikat = "D+";
        } else if (nilai >= 0 && nilai <= 54) {
            predikat = "D";
        } else {
            System.out.println("Nilai tidak valid!");
            return; // hentikan program jika nilai tidak valid
        }

        // Menentukan kriteria dengan switch-case
        switch (predikat) {
            case "A":
            case "A-":
                kriteria = "Sangat Baik";
                break;
            case "B+":
            case "B":
            case "B-":
                kriteria = "Baik";
                break;
            case "C+":
            case "C":
            case "C-":
                kriteria = "Cukup";
                break;
            case "D+":
            case "D":
                kriteria = "Kurang";
                break;
        }

        // Output hasil
        System.out.println("Nilai Angka : " + nilai);
        System.out.println("Predikat    : " + predikat);
        System.out.println("Kriteria    : " + kriteria);

        input.close();
    }
}



