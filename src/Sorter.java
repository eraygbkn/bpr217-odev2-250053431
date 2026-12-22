public class Sorter {
    public static long comparisonCount;
    private static boolean isGreater(Runner left, Runner right) { comparisonCount++; return left.compareTo(right) > 0; }
    public static void selectionSort(Runner[] runners) {
        for (int i = 0; i < runners.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < runners.length; j++) if (isGreater(runners[min], runners[j])) min = j;
            Runner temp = runners[i]; runners[i] = runners[min]; runners[min] = temp;
        }
    }
    public static void insertionSort(Runner[] runners) {
        for (int i = 1; i < runners.length; i++) {
            Runner current = runners[i]; int j = i - 1;
            while (j >= 0 && isGreater(runners[j], current)) { runners[j + 1] = runners[j]; j--; }
            runners[j + 1] = current;
        }
    }
    public static Runner[] mergeSort(Runner[] runners) {
        if (runners.length <= 1) return runners.clone();
        int mid = runners.length / 2;
        return merge(mergeSort(java.util.Arrays.copyOfRange(runners, 0, mid)), mergeSort(java.util.Arrays.copyOfRange(runners, mid, runners.length)));
    }
    private static Runner[] merge(Runner[] left, Runner[] right) {
        Runner[] result = new Runner[left.length + right.length]; int i=0,j=0,k=0;
        while (i<left.length && j<right.length) result[k++] = isGreater(left[i], right[j]) ? right[j++] : left[i++];
        while (i<left.length) result[k++]=left[i++]; while (j<right.length) result[k++]=right[j++]; return result;
    }
}
