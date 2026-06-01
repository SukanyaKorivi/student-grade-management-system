public class Student {
    private String name;
    private int rollNumber;
    private double[] marks;       // marks for 5 subjects
    private String[] subjects;

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.subjects = new String[]{"Maths", "Physics", "Chemistry", "English", "CS"};
        this.marks = new double[5];
    }

    public void setMarks(double[] marks) {
        for (int i = 0; i < 5; i++) {
            this.marks[i] = marks[i];
        }
    }

    public double calculateAverage() {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        return total / marks.length;
    }

    public double getTotal() {
        double total = 0;
        for (double m : marks) total += m;
        return total;
    }

    public String getGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }

    public boolean hasPassed() {
        for (double m : marks) {
            if (m < 35) return false;
        }
        return true;
    }

    public void displayReport() {
        System.out.println("\n========================================");
        System.out.println("  STUDENT REPORT CARD");
        System.out.println("========================================");
        System.out.println("  Name        : " + name);
        System.out.println("  Roll Number : " + rollNumber);
        System.out.println("----------------------------------------");
        System.out.println("  Subject        Marks");
        System.out.println("----------------------------------------");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("  %-14s  %.1f%n", subjects[i], marks[i]);
        }
        System.out.println("----------------------------------------");
        System.out.printf("  Total          : %.1f / 500%n", getTotal());
        System.out.printf("  Average        : %.2f%%%n", calculateAverage());
        System.out.println("  Grade          : " + getGrade());
        System.out.println("  Result         : " + (hasPassed() ? "PASS ✓" : "FAIL ✗"));
        System.out.println("========================================");
    }

    // Getters
    public String getName()     { return name; }
    public int getRollNumber()  { return rollNumber; }
    public double getAverage()  { return calculateAverage(); }
}
