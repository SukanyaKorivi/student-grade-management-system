import java.util.ArrayList;

public class GradeManager {
    private ArrayList<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✓ Student '" + s.getName() + "' added successfully.");
    }

    public Student findByRoll(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) return s;
        }
        return null;
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n========================================");
        System.out.println("        ALL STUDENTS SUMMARY");
        System.out.println("========================================");
        System.out.printf("  %-5s  %-15s  %-8s  %-6s%n", "Roll", "Name", "Average", "Grade");
        System.out.println("----------------------------------------");
        for (Student s : students) {
            System.out.printf("  %-5d  %-15s  %-8.2f  %-6s%n",
                s.getRollNumber(), s.getName(), s.getAverage(), s.getGrade());
        }
        System.out.println("========================================");
    }

    public void displayTopper() {
        if (students.isEmpty()) { System.out.println("No students."); return; }
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.getAverage() > topper.getAverage()) topper = s;
        }
        System.out.println("\n🏆 CLASS TOPPER: " + topper.getName() +
            " (Avg: " + String.format("%.2f", topper.getAverage()) + "%, Grade: " + topper.getGrade() + ")");
    }

    public void displayClassAverage() {
        if (students.isEmpty()) return;
        double sum = 0;
        for (Student s : students) sum += s.getAverage();
        System.out.printf("%n📊 Class Average: %.2f%%%n", sum / students.size());
    }

    public int getTotalStudents() { return students.size(); }
}
