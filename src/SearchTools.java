public class SearchTools {
    public static int inspectedCount;
    // Base case: index is past the final runner. Smaller problem: add this runner to the remaining suffix total.
    public static long totalSeconds(Runner[] runners, int index) { if (index >= runners.length) return 0; return runners[index].getFinishSeconds() + totalSeconds(runners, index + 1); }
    // Base case: index is past the final runner. Smaller problem: find the fastest runner in the suffix first.
    public static Runner fastest(Runner[] runners, int index) { if (index >= runners.length) return null; Runner next = fastest(runners, index + 1); return next == null || runners[index].compareTo(next) < 0 ? runners[index] : next; }
    // Base case: no runners remain. Smaller problem: count matches in the suffix and include this runner if equal.
    public static int countByCity(Runner[] runners, int index, String city) { if (index >= runners.length) return 0; return (runners[index].getCity().equals(city) ? 1 : 0) + countByCity(runners, index + 1, city); }
    // Base case: empty interval means absent. Smaller problem: recurse into the half that may contain the bib.
    public static int binarySearchByBib(Runner[] sortedByBib, int bib, int low, int high) { if (low > high) return -1; int middle = low + (high - low) / 2; inspectedCount++; int value = sortedByBib[middle].getBibNumber(); if (value == bib) return middle; return value < bib ? binarySearchByBib(sortedByBib, bib, middle + 1, high) : binarySearchByBib(sortedByBib, bib, low, middle - 1); }
    public static int linearSearchByName(Runner[] runners, String name) { for (int i = 0; i < runners.length; i++) { inspectedCount++; if (runners[i].getName().equals(name)) return i; } return -1; }
}
