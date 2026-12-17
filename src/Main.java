import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        System.out.println("Welcome! Loaded " + manager.getStudents().size() + " sample students.");

        while (true) {
            printMenu();
            int choice = readInt("Choose an option (0-8): ", 0, 8);

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> deleteStudent();
                case 3 -> updateStudent();
                case 4 -> printStudents(manager.getStudents(), false);
                case 5 -> searchStudent();
                case 6 -> sortStudents();
                case 7 -> {
                    System.out.println("\n--- Top 10 Students ---");
                    printStudents(manager.getTop10(), true);
                }
                case 8 -> compareSortingAlgorithms();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n====================================================");
        System.out.println("      STUDENT MANAGEMENT & RANKING SYSTEM");
        System.out.println("====================================================");
        System.out.println("1. Add Student");
        System.out.println("2. Delete Student");
        System.out.println("3. Update Student");
        System.out.println("4. Display All Students");
        System.out.println("5. Search Student (Linear / Binary Search)");
        System.out.println("6. Sort Students by Grade (Bubble / Selection / Merge)");
        System.out.println("7. Display Top 10 Students");
        System.out.println("8. Compare Sorting Algorithms Execution Time");
        System.out.println("0. Exit");
        System.out.println("----------------------------------------------------");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        int id = readInt("Enter Student ID: ", 1, Integer.MAX_VALUE);
        if (manager.exists(id)) {
            System.out.println("[!] A student with ID " + id + " already exists.");
            return;
        }
        String name = readNonEmpty("Enter Name: ");
        double grade = readDouble("Enter Grade (0 - 100): ", 0, 100);

        manager.addStudent(id, name, grade);
        System.out.println("[+] Student added successfully.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter Student ID to delete: ", 1, Integer.MAX_VALUE);
        if (manager.deleteStudent(id)) {
            System.out.println("[+] Student deleted successfully.");
        } else {
            System.out.println("[!] Student not found.");
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter Student ID to update: ", 1, Integer.MAX_VALUE);
        if (!manager.exists(id)) {
            System.out.println("[!] Student not found.");
            return;
        }
        String newName = readNonEmpty("Enter New Name: ");
        double newGrade = readDouble("Enter New Grade (0 - 100): ", 0, 100);

        manager.updateStudent(id, newName, newGrade);
        System.out.println("[+] Student updated successfully.");
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        System.out.println("1. By ID   - Linear Search");
        System.out.println("2. By ID   - Binary Search");
        System.out.println("3. By Name - Linear Search (partial match)");
        System.out.println("4. By Name - Binary Search (exact match)");
        int option = readInt("Choose search type (1-4): ", 1, 4);

        ArrayList<Student> results = new ArrayList<>();
        if (option == 1 || option == 2) {
            int id = readInt("Enter Student ID: ", 1, Integer.MAX_VALUE);
            Student found = manager.searchById(id, option == 2);
            if (found != null) results.add(found);
        } else {
            String name = readNonEmpty("Enter Student Name: ");
            results = manager.searchByName(name, option == 4);
        }

        if (results.isEmpty()) {
            System.out.println("[!] No matching student found.");
        } else {
            printStudents(results, false);
        }
    }

    private static void sortStudents() {
        System.out.println("\n--- Sort Students by Grade ---");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Merge Sort");
        int algo = readInt("Choose algorithm (1-3): ", 1, 3);

        System.out.println("1. Descending (Highest first)");
        System.out.println("2. Ascending  (Lowest first)");
        boolean descending = readInt("Choose order (1-2): ", 1, 2) == 1;

        Algorithms.SortStats stats = manager.sortByGrade(algo, descending);
        String algoName = (algo == 1) ? "Bubble Sort" : (algo == 2 ? "Selection Sort" : "Merge Sort");

        System.out.printf("%n[+] Sorted using %s | Comparisons: %d | Swaps/Writes: %d | Time: %.4f ms%n",
                algoName, stats.comparisons, stats.swaps, stats.timeMs);
        printStudents(manager.getStudents(), descending);
    }

    private static void compareSortingAlgorithms() {
        System.out.println("\n--- Compare Sorting Algorithms ---");
        System.out.println("1. Use current students (" + manager.getStudents().size() + ")");
        System.out.println("2. Generate random students (e.g. 1000, 5000, 10000)");
        int mode = readInt("Choose option (1-2): ", 1, 2);

        ArrayList<Student> data;
        if (mode == 1) {
            data = manager.getStudents();
        } else {
            int n = readInt("Enter number of random students (10 - 30000): ", 10, 30000);
            data = StudentManager.generateRandomStudents(n);
        }

        ArrayList<Student> copy1 = new ArrayList<>(data);
        ArrayList<Student> copy2 = new ArrayList<>(data);
        ArrayList<Student> copy3 = new ArrayList<>(data);

        Algorithms.SortStats bubble = Algorithms.bubbleSort(copy1, Algorithms.BY_GRADE_DESC);
        Algorithms.SortStats selection = Algorithms.selectionSort(copy2, Algorithms.BY_GRADE_DESC);
        Algorithms.SortStats merge = Algorithms.mergeSort(copy3, Algorithms.BY_GRADE_DESC);

        System.out.println("\nResults on " + data.size() + " students (descending by grade):");
        System.out.println("=========================================================================");
        System.out.printf("%-16s %-12s %-14s %-14s %-12s%n",
                "Algorithm", "Complexity", "Comparisons", "Swaps/Writes", "Time (ms)");
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("%-16s %-12s %-14d %-14d %.4f%n",
                "Bubble Sort", "O(n^2)", bubble.comparisons, bubble.swaps, bubble.timeMs);
        System.out.printf("%-16s %-12s %-14d %-14d %.4f%n",
                "Selection Sort", "O(n^2)", selection.comparisons, selection.swaps, selection.timeMs);
        System.out.printf("%-16s %-12s %-14d %-14d %.4f%n",
                "Merge Sort", "O(n log n)", merge.comparisons, merge.swaps, merge.timeMs);
        System.out.println("=========================================================================");
    }

    private static void printStudents(ArrayList<Student> list, boolean showRank) {
        if (list.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        String line = showRank ? "========================================================"
                               : "================================================";
        System.out.println(line);
        if (showRank) {
            System.out.printf("%-6s %-8s %-24s %-8s %-6s%n", "Rank", "ID", "Name", "Grade", "Letter");
        } else {
            System.out.printf("%-8s %-24s %-8s %-6s%n", "ID", "Name", "Grade", "Letter");
        }
        System.out.println(line.replace('=', '-'));

        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            if (showRank) {
                System.out.printf("%-6d %-8d %-24s %-8.2f %-6s%n",
                        i + 1, s.getId(), s.getName(), s.getGrade(), s.getLetterGrade());
            } else {
                System.out.printf("%-8d %-24s %-8.2f %-6s%n",
                        s.getId(), s.getName(), s.getGrade(), s.getLetterGrade());
            }
        }
        System.out.println(line);
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("[!] Please enter a valid number.");
        }
    }

    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("[!] Please enter a valid number between " + min + " and " + max + ".");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("[!] Input cannot be empty.");
        }
    }
}
