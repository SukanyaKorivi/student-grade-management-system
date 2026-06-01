import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static GradeManager manager = new GradeManager();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   STUDENT GRADE MANAGEMENT SYSTEM   ║");
        System.out.println("╚══════════════════════════════════════╝");

        // Pre-load sample data so the program works instantly on run
        loadSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addNewStudent();            break;
                case 2: viewStudentReport();        break;
                case 3: manager.displayAll();       break;
                case 4: manager.displayTopper();
                        manager.displayClassAverage(); break;
                case 5: running = false;
                        System.out.println("\nGoodbye! 👋"); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n──────────────────────────────────────");
        System.out.println("  1. Add New Student");
        System.out.println("  2. View Student Report Card");
        System.out.println("  3. View All Students");
        System.out.println("  4. View Class Topper & Average");
        System.out.println("  5. Exit");
        System.out.println("──────────────────────────────────────");
    }

    static void addNewStudent() {
        System.out.print("\nEnter student name: ");
        String name = sc.nextLine().trim();
        int roll = readInt("Enter roll number: ");

        if (manager.findByRoll(roll) != null) {
            System.out.println("⚠ Roll number already exists!");
            return;
        }

        String[] subjects = {"Maths", "Physics", "Chemistry", "English", "CS"};
        double[] marks = new double[5];
        System.out.println("Enter marks (0–100) for each subject:");
        for (int i = 0; i < 5; i++) {
            marks[i] = readDouble("  " + subjects[i] + ": ");
        }

        Student s = new Student(name, roll);
        s.setMarks(marks);
        manager.addStudent(s);
        s.displayReport();
    }

    static void viewStudentReport() {
        int roll = readInt("\nEnter roll number: ");
        Student s = manager.findByRoll(roll);
        if (s == null) System.out.println("⚠ Student not found.");
        else s.displayReport();
    }

    static void loadSampleData() {
        String[][] data = {
            {"Ravi Kumar",   "1",  "88", "76", "92", "85", "90"},
            {"Priya Sharma", "2",  "72", "68", "75", "80", "70"},
            {"Ankit Singh",  "3",  "55", "60", "50", "65", "58"},
            {"Sneha Patel",  "4",  "95", "91", "88", "94", "97"},
            {"Rahul Gupta",  "5",  "40", "38", "45", "50", "42"},
        };
        for (String[] d : data) {
            Student s = new Student(d[0], Integer.parseInt(d[1]));
            double[] marks = new double[5];
            for (int i = 0; i < 5; i++) marks[i] = Double.parseDouble(d[i + 2]);
            s.setMarks(marks);
            manager.addStudent(s);
        }
        System.out.println("\n✓ Sample data loaded (5 students).\n");
    }

    // Helper: safe int read
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }

    // Helper: safe double read with range check
    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= 0 && v <= 100) return v;
                System.out.println("  Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }
}
