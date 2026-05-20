import java.util.ArrayList;
import java.util.Collections;

public class SortingSearching {
    public static void main(String[] args) {
        ArrayList<Integer> tinggiA = new ArrayList<>();
        tinggiA.add(168);
        tinggiA.add(170);
        tinggiA.add(165);
        tinggiA.add(168);
        tinggiA.add(172);
        tinggiA.add(170);
        tinggiA.add(169);
        tinggiA.add(165);
        tinggiA.add(171);
        tinggiA.add(166);

        ArrayList<Integer> beratA = new ArrayList<>();
        beratA.add(50);
        beratA.add(60);
        beratA.add(56);
        beratA.add(55);
        beratA.add(60);
        beratA.add(70);
        beratA.add(66);
        beratA.add(56);
        beratA.add(72);
        beratA.add(56);

        ArrayList<Integer> tinggiB = new ArrayList<>();
        tinggiB.add(170);
        tinggiB.add(167);
        tinggiB.add(165);
        tinggiB.add(166);
        tinggiB.add(168);
        tinggiB.add(175);
        tinggiB.add(172);
        tinggiB.add(171);
        tinggiB.add(168);
        tinggiB.add(169);

        ArrayList<Integer> beratB = new ArrayList<>();
        beratB.add(66);
        beratB.add(60);
        beratB.add(59);
        beratB.add(58);
        beratB.add(58);
        beratB.add(71);
        beratB.add(68);
        beratB.add(68);
        beratB.add(65);
        beratB.add(60);

        System.out.println("TIM A");
        for (int i = 0; i < tinggiA.size(); i++) {
            System.out.println("Tinggi: " + tinggiA.get(i) + " cm, Berat: " + beratA.get(i) + " kg");
        }
        System.out.println("TIM B");
        for (int i = 0; i < tinggiB.size(); i++) {
            System.out.println("Tinggi: " + tinggiB.get(i) + " cm, Berat: " + beratB.get(i) + " kg");
        }

        //SORTING TINGGI ASCENDING
        Collections.sort(tinggiA);
        System.out.println("\nTIM A - TINGGI ASCENDING");
        System.out.println(tinggiA);

        Collections.sort(tinggiB);
        System.out.println("\nTIM B - TINGGI ASCENDING");
        System.out.println(tinggiB);

        //SORTING TINGGI DESCENDING
        Collections.sort(tinggiA, Collections.reverseOrder());
        System.out.println("\nTIM A - TINGGI DESCENDING");
        System.out.println(tinggiA);

        Collections.sort(tinggiB, Collections.reverseOrder());
        System.out.println("\nTIM B - TINGGI DESCENDING");
        System.out.println(tinggiB);

        //SORTING BERAT ASCENDING
        Collections.sort(beratA);
        System.out.println("\nTIM A - BERAT ASCENDING");
        System.out.println(beratA);

        Collections.sort(beratB);
        System.out.println("\nTIM B - BERAT ASCENDING");
        System.out.println(beratB);

        //SORTING BERAT DESCENDING
        Collections.sort(beratA, Collections.reverseOrder());
        System.out.println("\nTIM A - BERAT DESCENDING");
        System.out.println(beratA);

        Collections.sort(beratB, Collections.reverseOrder());
        System.out.println("\nTIM B - BERAT DESCENDING");
        System.out.println(beratB);

        //MAKSIMUM MINIMUM
        System.out.println("\nMAX MIN TIM A");
        System.out.println("Tinggi Maksimum: " + Collections.max(tinggiA));
        System.out.println("Tinggi Minimum: " + Collections.min(tinggiA));
        System.out.println("Berat Maksimum: " + Collections.max(beratA));
        System.out.println("Berat Minimum: " + Collections.min(beratA));

        System.out.println("\nMAX MIN TIM B");
        System.out.println("Tinggi Maksimum: " + Collections.max(tinggiB));
        System.out.println("Tinggi Minimum: " + Collections.min(tinggiB));
        System.out.println("Berat Maksimum: " + Collections.max(beratB));
        System.out.println("Berat Minimum: " + Collections.min(beratB));

        //COPY TIM B KE TIM C
        ArrayList<Integer> tinggiC = new ArrayList<>(tinggiB);
        ArrayList<Integer> beratC = new ArrayList<>(beratB);
        tinggiC.addAll(tinggiB);
        beratC.addAll(beratB);
        System.out.println("\nTIM C (COPY TIM B)");
        for (int i = 0; i < tinggiC.size(); i++) {
            System.out.println("Tinggi: " + tinggiC.get(i) + " cm, Berat: " + beratC.get(i) + " kg");
        }

        //BINARY SEARCH
        Collections.sort(tinggiB);
        System.out.println("\nBINARY SEARCH - TIM B");
        int hasil168 = Collections.binarySearch(tinggiB, 168);
        int hasil160 = Collections.binarySearch(tinggiB, 160);
        System.out.println("Index tinggi 168: " + hasil168);
        System.out.println("Index tinggi 160: " + hasil160);

        int jumlah168 = Collections.frequency(tinggiB, 168);
        int jumlah160 = Collections.frequency(tinggiB, 160);
        System.out.println("Jumlah tinggi 168: " + jumlah168);
        System.out.println("Jumlah tinggi 160: " + jumlah160);

        Collections.sort(beratA);
        System.out.println("\nBINARY SEARCH - TIM A");
        int hasil56 = Collections.binarySearch(beratA, 56);
        int hasil53 = Collections.binarySearch(beratA, 53);
        System.out.println("Index berat 56: " + hasil56);
        System.out.println("Index berat 53: " + hasil53);

        int jumlah56 = Collections.frequency(beratA, 56);
        int jumlah53 = Collections.frequency(beratA, 53);
        System.out.println("Jumlah berat 56: " + jumlah56);
        System.out.println("Jumlah berat 53: " + jumlah53);

        //DISJOINT
        boolean tinggiSama = !Collections.disjoint(tinggiA, tinggiB);
        boolean beratSama = !Collections.disjoint(beratA, beratB);
        System.out.println("\nApakah ada tinggi yang sama?");
        System.out.println(tinggiSama);
        System.out.println("Apakah ada berat yang sama?");
        System.out.println(beratSama);
    }
}