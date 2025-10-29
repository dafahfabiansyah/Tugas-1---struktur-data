import java.util.LinkedList;

public class Main {
    public static void main() {
        // Soal 1: deklarasi variabel integer 'StrukturBaris'
        Integer StrukturBaris = 5;
        System.out.println("StrukturBaris: " + StrukturBaris);

        // Soal 2: deklarasi variabel string 'KataBaru'
        String KataBaru = "Deklarasi tipe data String";
        System.out.println("KataBaru: " + KataBaru);

        // Soal 3: array satu dimensi 'empatAngka' (07, 10, 20, 23)
        int[] empatAngka = new int[4];
        empatAngka[0] = 07;
        empatAngka[1] = 10;
        empatAngka[2] = 20;
        empatAngka[3] = 23;

        System.out.println("\nempatAngka:");
        for (int i = 0; i < empatAngka.length; i++) {
            System.out.println(empatAngka[i]);
        }

        // Soal 4: array dua dimensi 'Angka' (1, 3, 5, 14, 19, 20, 22, 27, 29)
        String[][] Angka = {
            {"1", "3", "5"},
            {"14", "19", "20"},
            {"22", "27", "29"}
        };

        System.out.println("\narray dua dimensi):");
        for (int i = 0; i < Angka.length; i++) {
            for (int j = 0; j < Angka[i].length; j++) {
                System.out.println(Angka[i][j]);
            }
        }

        // Soal 5: linkedList 'listAngka' (22, 19, 44, 60, 72)
        LinkedList<String> listAngka = new LinkedList<>();
        listAngka.add("22");
        listAngka.add("19");
        listAngka.add("44");
        listAngka.add("60");
        listAngka.add("72");

        System.out.println("\nlistAngka:");
        for (int i = 0; i < listAngka.size(); i++) {
            System.out.println(listAngka.get(i));
        }
    }
}