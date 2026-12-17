import java.util.ArrayList;
import java.util.Comparator;

public class Algorithms {

    // Stores simple performance stats for each sorting run
    public static class SortStats {
        public long comparisons;
        public long swaps;
        public double timeMs;
    }

    // ==================== COMPARATORS ====================

    public static final Comparator<Student> BY_GRADE_DESC =
            (a, b) -> Double.compare(b.getGrade(), a.getGrade());

    public static final Comparator<Student> BY_GRADE_ASC =
            (a, b) -> Double.compare(a.getGrade(), b.getGrade());

    public static final Comparator<Student> BY_ID_ASC =
            (a, b) -> Integer.compare(a.getId(), b.getId());

    public static final Comparator<Student> BY_NAME_ASC =
            (a, b) -> a.getName().compareToIgnoreCase(b.getName());

    // ==================== BUBBLE SORT ====================
    // Time: Best O(n), Average/Worst O(n^2) | Space: O(1)
    public static SortStats bubbleSort(ArrayList<Student> list, Comparator<Student> cmp) {
        SortStats stats = new SortStats();
        long start = System.nanoTime();

        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                stats.comparisons++;
                if (cmp.compare(list.get(j), list.get(j + 1)) > 0) {
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    stats.swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // Already sorted
            }
        }

        stats.timeMs = (System.nanoTime() - start) / 1_000_000.0;
        return stats;
    }

    // ==================== SELECTION SORT ====================
    // Time: Best/Average/Worst O(n^2) | Space: O(1)
    public static SortStats selectionSort(ArrayList<Student> list, Comparator<Student> cmp) {
        SortStats stats = new SortStats();
        long start = System.nanoTime();

        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int bestIndex = i;
            for (int j = i + 1; j < n; j++) {
                stats.comparisons++;
                if (cmp.compare(list.get(j), list.get(bestIndex)) < 0) {
                    bestIndex = j;
                }
            }
            if (bestIndex != i) {
                Student temp = list.get(i);
                list.set(i, list.get(bestIndex));
                list.set(bestIndex, temp);
                stats.swaps++;
            }
        }

        stats.timeMs = (System.nanoTime() - start) / 1_000_000.0;
        return stats;
    }

    // ==================== MERGE SORT ====================
    // Time: Best/Average/Worst O(n log n) | Space: O(n)
    public static SortStats mergeSort(ArrayList<Student> list, Comparator<Student> cmp) {
        SortStats stats = new SortStats();
        long start = System.nanoTime();

        if (list.size() > 1) {
            mergeSortHelper(list, 0, list.size() - 1, cmp, stats);
        }

        stats.timeMs = (System.nanoTime() - start) / 1_000_000.0;
        return stats;
    }

    private static void mergeSortHelper(ArrayList<Student> list, int left, int right,
                                        Comparator<Student> cmp, SortStats stats) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;
        mergeSortHelper(list, left, mid, cmp, stats);
        mergeSortHelper(list, mid + 1, right, cmp, stats);
        merge(list, left, mid, right, cmp, stats);
    }

    private static void merge(ArrayList<Student> list, int left, int mid, int right,
                              Comparator<Student> cmp, SortStats stats) {
        ArrayList<Student> leftPart = new ArrayList<>(list.subList(left, mid + 1));
        ArrayList<Student> rightPart = new ArrayList<>(list.subList(mid + 1, right + 1));

        int i = 0, j = 0, k = left;
        while (i < leftPart.size() && j < rightPart.size()) {
            stats.comparisons++;
            if (cmp.compare(leftPart.get(i), rightPart.get(j)) <= 0) {
                list.set(k++, leftPart.get(i++));
            } else {
                list.set(k++, rightPart.get(j++));
            }
            stats.swaps++;
        }

        while (i < leftPart.size()) {
            list.set(k++, leftPart.get(i++));
            stats.swaps++;
        }

        while (j < rightPart.size()) {
            list.set(k++, rightPart.get(j++));
            stats.swaps++;
        }
    }

    // ==================== LINEAR SEARCH ====================
    // Time: O(n) | Works on unsorted lists
    public static int linearSearchById(ArrayList<Student> list, int targetId) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == targetId) {
                return i;
            }
        }
        return -1;
    }

    public static ArrayList<Student> linearSearchByName(ArrayList<Student> list, String query) {
        ArrayList<Student> matches = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        for (Student s : list) {
            if (s.getName().toLowerCase().contains(lowerQuery)) {
                matches.add(s);
            }
        }
        return matches;
    }

    // ==================== BINARY SEARCH ====================
    // Time: O(log n) | Requires the list to be sorted by the search key
    public static int binarySearchById(ArrayList<Student> sortedList, int targetId) {
        int low = 0;
        int high = sortedList.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midId = sortedList.get(mid).getId();

            if (midId == targetId) {
                return mid;
            } else if (midId < targetId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static ArrayList<Student> binarySearchByName(ArrayList<Student> sortedList, String exactName) {
        ArrayList<Student> matches = new ArrayList<>();
        int low = 0;
        int high = sortedList.size() - 1;
        int found = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = sortedList.get(mid).getName().compareToIgnoreCase(exactName);

            if (cmp == 0) {
                found = mid;
                break;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Collect all students with the exact same name
        if (found != -1) {
            int left = found;
            while (left > 0 && sortedList.get(left - 1).getName().equalsIgnoreCase(exactName)) {
                left--;
            }
            int right = found;
            while (right + 1 < sortedList.size()
                    && sortedList.get(right + 1).getName().equalsIgnoreCase(exactName)) {
                right++;
            }
            for (int i = left; i <= right; i++) {
                matches.add(sortedList.get(i));
            }
        }
        return matches;
    }
}
