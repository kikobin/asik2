import java.util.Arrays;

public class Experiment {
    Sorter sorter;
    Searcher searcher;

    public Experiment(Sorter s, Searcher sr) {
        sorter = s;
        searcher = sr;
    }

    public long sortTime(int[] arr, String type) {
        int[] a = Arrays.copyOf(arr, arr.length);
        long t = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(a);
        } else {
            sorter.advancedSort(a);
        }

        return System.nanoTime() - t;
    }

    public long searchTime(int[] arr, int x) {
        long t = System.nanoTime();
        searcher.search(arr, x);
        return System.nanoTime() - t;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int s : sizes) {
            System.out.println("size = " + s);

            int[] r = sorter.generateRandomArray(s);
            int[] sorted = sorter.generateSortedArray(s);

            long b1 = sortTime(r, "basic");
            long m1 = sortTime(r, "advanced");

            long b2 = sortTime(sorted, "basic");
            long m2 = sortTime(sorted, "advanced");

            long sr = searchTime(r, r[s/2]);
            long ss = searchTime(sorted, sorted[s/2]);

            System.out.println("random: bubble=" + b1 + " merge=" + m1 + " search=" + sr);
            System.out.println("sorted: bubble=" + b2 + " merge=" + m2 + " search=" + ss);

            if (s == 10) {
                System.out.println("example:");
                sorter.printArray(r);

                int[] ex = Arrays.copyOf(r, r.length);
                sorter.basicSort(ex);

                sorter.printArray(ex);
            }

            System.out.println();
        }
    }
}