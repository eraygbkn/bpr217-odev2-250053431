import java.util.Arrays;

public class Main {
    private static final long STUDENT_NUMBER = 250053431L;
    private static final String STUDENT_NAME = "Eray Göğebakan";

    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 2 | " + STUDENT_NAME + " | " + STUDENT_NUMBER);
        Runner[] runners = RunnerGenerator.generate(1000, STUDENT_NUMBER);
        System.out.println("İlk 5 koşucu:");
        for (int i = 0; i < 5; i++) System.out.println(runners[i]);
        long total = SearchTools.totalSeconds(runners, 0);
        System.out.println("Toplam süre (sn): " + total + "; ortalama (sn): " + total / runners.length);
        System.out.println("En hızlı: " + SearchTools.fastest(runners, 0));
        System.out.println("Alanya koşucu sayısı: " + SearchTools.countByCity(runners, 0, "Alanya"));
        SearchTools.inspectedCount = 0;
        int foundBib = SearchTools.binarySearchByBib(runners, 1500, 0, runners.length - 1);
        System.out.println("İkili arama 1500: indeks=" + foundBib + "; incelenen=" + SearchTools.inspectedCount);
        SearchTools.inspectedCount = 0;
        int missingBib = SearchTools.binarySearchByBib(runners, 9999, 0, runners.length - 1);
        System.out.println("İkili arama 9999: indeks=" + missingBib + "; incelenen=" + SearchTools.inspectedCount);
        SearchTools.inspectedCount = 0;
        int lastName = SearchTools.linearSearchByName(runners, runners[999].getName());
        System.out.println("Ad arama (son koşucunun adı): indeks=" + lastName + "; incelenen=" + SearchTools.inspectedCount);
        SearchTools.inspectedCount = 0;
        int absentName = SearchTools.linearSearchByName(runners, "Ali Veli");
        System.out.println("Ad arama Ali Veli: indeks=" + absentName + "; incelenen=" + SearchTools.inspectedCount);
        System.out.println("\nKoşucu sayısı\tAlgoritma\tKarşılaştırma\tSüre (ms)\tDoğrulama");
        for (int count : new int[]{100, 1000, 10000}) {
            Runner[] data = RunnerGenerator.generate(count, STUDENT_NUMBER);
            Runner[] expected = data.clone(); Arrays.sort(expected);
            for (String algorithm : new String[]{"Selection", "Insertion", "Merge"}) {
                Runner[] copy = data.clone(); Sorter.comparisonCount = 0;
                long start = System.nanoTime();
                Runner[] actual;
                if (algorithm.equals("Selection")) { Sorter.selectionSort(copy); actual = copy; }
                else if (algorithm.equals("Insertion")) { Sorter.insertionSort(copy); actual = copy; }
                else actual = Sorter.mergeSort(copy);
                double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
                System.out.printf("%d\t%s\t%d\t%.3f\t%s%n", count, algorithm, Sorter.comparisonCount, elapsedMs, sameTimes(actual, expected) ? "doğru" : "hatalı");
            }
        }
        System.out.println("\nKararlılık deneyi (Selection / Insertion):");
        Runner[] stableData = {
            new Runner(1001, "Ali", "Alanya", 12000), new Runner(1002, "Banu", "Konya", 11000),
            new Runner(1003, "Cem", "Alanya", 12000), new Runner(1004, "Duru", "İzmir", 10500),
            new Runner(1005, "Eda", "Antalya", 11000), new Runner(1006, "Fatih", "Ankara", 12000),
            new Runner(1007, "Gül", "Manavgat", 10500), new Runner(1008, "Hakan", "Alanya", 11000)};
        Runner[] selection = stableData.clone(); Sorter.selectionSort(selection); printRunners("Selection", selection);
        Runner[] insertion = stableData.clone(); Sorter.insertionSort(insertion); printRunners("Insertion", insertion);
        Runner[] eray = {new Runner(2001, "Eray Göğebakan", "Antalya", 13000)};
        System.out.println("Ek örnek: " + eray[0]);
        // 100000 koşuculu çağrı yığını deneyi, ayrıca rapor için elle çalıştırılır:
        // Runner[] stress = RunnerGenerator.generate(100000, STUDENT_NUMBER);
        // System.out.println(SearchTools.totalSeconds(stress, 0));
    }
    private static boolean sameTimes(Runner[] actual, Runner[] expected) {
        if (actual.length != expected.length) return false;
        for (int i = 0; i < actual.length; i++) if (actual[i].getFinishSeconds() != expected[i].getFinishSeconds()) return false;
        return true;
    }
    private static void printRunners(String label, Runner[] runners) {
        System.out.print(label + ": "); for (Runner runner : runners) System.out.print(runner.getBibNumber() + " "); System.out.println();
    }
}
