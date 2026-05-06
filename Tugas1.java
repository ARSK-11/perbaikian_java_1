import java.util.LinkedList;

public class Tugas1 {

    public static void main(String[] args) {

        float StrukturBaris = 10.5f;

        String SusunanKataBaru = "Pemrograman Struktur Data Java";

        int[] DelapanAngka = {10, 12, 18, 23, 33, 58, 67, 82};

        String[][] DuaAngka = {
                {"2", "4", "6"},
                {"8", "10", "12"},
                {"14", "16", "18"}
        };

        LinkedList<Integer> UrutanListAngka = new LinkedList<>();

        UrutanListAngka.add(15);
        UrutanListAngka.add(28);
        UrutanListAngka.add(33);
        UrutanListAngka.add(47);
        UrutanListAngka.add(59);


        System.out.println("=== HASIL TUGAS JAVA ===");

        System.out.println("\n1. Variabel Float");
        System.out.println(StrukturBaris);

        System.out.println("\n2. Variabel String");
        System.out.println(SusunanKataBaru);

        System.out.println("\n3. Array Integer");
        for (int angka : DelapanAngka) {
            System.out.print(angka + " ");
        }

        System.out.println("\n\n4. Array Dua Dimensi");
        for (int i = 0; i < DuaAngka.length; i++) {
            for (int j = 0; j < DuaAngka[i].length; j++) {
                System.out.print(DuaAngka[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n5. Linked List");
        System.out.println(UrutanListAngka);
    }
}
