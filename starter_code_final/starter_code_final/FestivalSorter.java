import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.time.LocalDateTime;

public final class FestivalSorter {
    private FestivalSorter() {
    }

    /**
     * Task 5: sort in festival display order using recursive quicksort.
     * Do not replace this with List.sort(), Collections.sort(), streams.sorted(), etc.
     */

    private static int comparisonCount = 0;

    public static void quickSort(List<FestivalEvent> events) {
        if (events == null) throw new IllegalArgumentException("events cannot be null");
        if (events.size() < 2) return;
        quickSort(events, 0, events.size() - 1);
    }

    private static void quickSort(List<FestivalEvent> events, int low, int high) {
        // TODO Task 5: recursive quicksort implementation.
        if (low < high) {
            int p = partition(events, low, high);
            quickSort(events, low, p - 1);
            quickSort(events, p + 1, high);

        }
    }

    private static int partition(List<FestivalEvent> events, int low, int high) {
        int middle = low + (high - low) / 2;
        FestivalEvent pivot = events.get(middle);

        // Move pivot to the end to make a conventional partition easy to implement.
        swap(events, middle, high);
        int store = low;

        for (int i = low; i < high; i++) {
            if (compareEvents(events.get(i), pivot) <= 0) {
                swap(events, i, store);
                store++;
            }
        }
        swap(events, store, high);
        return store;
    }

    /**
     * Required ordering:
     * 1. start time ascending
     * 2. for equal start times, expected audience descending
     * 3. if still equal, title alphabetically, ignoring case
     */
    static int compareEvents(FestivalEvent a, FestivalEvent b) {
        comparisonCount++;
        int c = a.getStartTime().compareTo(b.getStartTime());
        if (c != 0) return c;

        c = Integer.compare(b.getExpectedAudience(), a.getExpectedAudience()); // swapped, so larger audience first

        if (c != 0) return c;

        return a.getTitle().compareToIgnoreCase(b.getTitle());
    }

    private static void swap(List<FestivalEvent> events, int i, int j) {
        FestivalEvent tmp = events.get(i);
        events.set(i, events.get(j));
        events.set(j, tmp);
    }

    public static void resetComparisonCount() {
        comparisonCount = 0;
    }

    public static int getComparisonCount() {
        return comparisonCount;
    }

    //used for showing the number of comparisons which happen for each dataset
    private static void datasetTests(String datasetName, List<FestivalEvent> events) {
        resetComparisonCount();
        quickSort(events);

        System.out.println(datasetName + ": " + getComparisonCount() + " comparisons.");

    }


    public static void main(String[] args) {
        //will show the number of comparisons for the chronological dataset
        datasetTests("Chronological", new ArrayList<>(EventData.chronological()));

        //shows chronological but reverses the order
        List<FestivalEvent> reversed = new ArrayList<>(EventData.chronological());
        Collections.reverse(reversed);
        datasetTests("Reverse Chronological", reversed);

        //shows comparisons for ordering C
        datasetTests("Ordering C", new ArrayList<>(EventData.orderingC()));

        //dataset of 200 events which will also be shuffled
        datasetTests("Dataset of 200 (sorted)", new ArrayList<>(EventData.generated(200)));


        datasetTests("Dataset of 200 (shuffled)", new ArrayList<>(EventData.generatedShuffled(200)));

        //dataset of 1000 events
        datasetTests("Dataset of 1000 (sorted)", new ArrayList<>(EventData.generated(1000)));

        datasetTests("Dataset of 1000 (shuffled)", new ArrayList<>(EventData.generatedShuffled(1000)));

        //for sorting events which are identical
        for (int numberOfDiscos : new int[]{100, 200, 400, 800}) {
            List<FestivalEvent> disco = new ArrayList<>();

            //adds the same identical event k number of times to 4 different sets
            for (int i = 0; i < numberOfDiscos; i++) {

                //every thing is identical except the id
                disco.add(new Performance("S" + i, "Silent Disco", LocalDateTime.of(2026, 7, 18, 22, 0), 45, 300, "Main Stage", "DJ"));
            }
            datasetTests("disco " + numberOfDiscos, disco);
        }

            }
        }


