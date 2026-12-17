import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

public class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();

    public StudentManager() {
        loadSampleData();
    }

    public boolean exists(int id) {
        return Algorithms.linearSearchById(students, id) != -1;
    }

    public boolean addStudent(int id, String name, double grade) {
        if (exists(id)) {
            return false;
        }
        students.add(new Student(id, name, grade));
        return true;
    }

    public boolean deleteStudent(int id) {
        int index = Algorithms.linearSearchById(students, id);
        if (index == -1) {
            return false;
        }
        students.remove(index);
        return true;
    }

    public boolean updateStudent(int id, String newName, double newGrade) {
        int index = Algorithms.linearSearchById(students, id);
        if (index == -1) {
            return false;
        }
        Student s = students.get(index);
        s.setName(newName);
        s.setGrade(newGrade);
        return true;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Student searchById(int id, boolean useBinary) {
        if (!useBinary) {
            int idx = Algorithms.linearSearchById(students, id);
            return idx == -1 ? null : students.get(idx);
        }

        // Binary search requires a sorted list, so we sort a copy by ID using Merge Sort
        ArrayList<Student> sortedCopy = new ArrayList<>(students);
        Algorithms.mergeSort(sortedCopy, Algorithms.BY_ID_ASC);
        int idx = Algorithms.binarySearchById(sortedCopy, id);
        return idx == -1 ? null : sortedCopy.get(idx);
    }

    public ArrayList<Student> searchByName(String name, boolean useBinary) {
        if (!useBinary) {
            return Algorithms.linearSearchByName(students, name);
        }

        // Binary search requires a sorted list, so we sort a copy by Name using Merge Sort
        ArrayList<Student> sortedCopy = new ArrayList<>(students);
        Algorithms.mergeSort(sortedCopy, Algorithms.BY_NAME_ASC);
        return Algorithms.binarySearchByName(sortedCopy, name);
    }

    public Algorithms.SortStats sortByGrade(int algorithmChoice, boolean descending) {
        Comparator<Student> cmp = descending ? Algorithms.BY_GRADE_DESC : Algorithms.BY_GRADE_ASC;
        if (algorithmChoice == 1) {
            return Algorithms.bubbleSort(students, cmp);
        } else if (algorithmChoice == 2) {
            return Algorithms.selectionSort(students, cmp);
        } else {
            return Algorithms.mergeSort(students, cmp);
        }
    }

    public ArrayList<Student> getTop10() {
        ArrayList<Student> copy = new ArrayList<>(students);
        Algorithms.mergeSort(copy, Algorithms.BY_GRADE_DESC);
        int limit = Math.min(10, copy.size());
        return new ArrayList<>(copy.subList(0, limit));
    }

    public static ArrayList<Student> generateRandomStudents(int count) {
        String[] names = {
            "Ahmed", "Mohamed", "Omar", "Youssef", "Ali", "Karim",
            "Sara", "Mariam", "Salma", "Nour", "Hana", "Farah"
        };
        Random random = new Random(42);
        ArrayList<Student> list = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            String name = names[random.nextInt(names.length)] + " #" + (i + 1);
            double grade = Math.round((40.0 + random.nextDouble() * 60.0) * 100.0) / 100.0;
            list.add(new Student(1000 + i, name, grade));
        }
        return list;
    }

    private void loadSampleData() {
        students.add(new Student(105, "Ahmed Hassan", 88.5));
        students.add(new Student(101, "Sara Mohamed", 95.0));
        students.add(new Student(112, "Omar Khaled", 76.2));
        students.add(new Student(108, "Nour El-Din", 91.8));
        students.add(new Student(103, "Mariam Youssef", 84.0));
        students.add(new Student(115, "Youssef Tarek", 69.5));
        students.add(new Student(102, "Salma Ibrahim", 97.4));
        students.add(new Student(110, "Karim Adel", 73.0));
        students.add(new Student(107, "Hana Mahmoud", 89.2));
        students.add(new Student(114, "Ziad Mostafa", 62.5));
        students.add(new Student(104, "Farah Nabil", 93.6));
        students.add(new Student(109, "Ali Sherif", 81.0));
        students.add(new Student(111, "Laila Samir", 86.7));
        students.add(new Student(106, "Mostafa Wael", 58.0));
        students.add(new Student(113, "Jana Hesham", 90.3));
    }
}
