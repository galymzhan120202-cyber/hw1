public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;


    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size <= 0) size = 1;
        this.students = new Student[size];
    }


    public boolean addStudent(Student s, int index) {
        if (s == null) return false;
        if (index < 0 || index >= students.length) return false;
        students[index] = s;
        return true;
    }


    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student st : students) {
            if (st != null) {
                sum += st.getGpa();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return sum / count;
    }


    public Student highestCreditStudent() {
        Student best = null;
        for (Student st : students) {
            if (st == null) continue;
            if (best == null || st.getCredits() > best.getCredits()) {
                best = st;
            }
        }
        return best;
    }


    public String toString() {
        int filled = 0;
        for (Student st : students) {
            if (st != null) filled++;
        }

        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", capacity=" + students.length +
                ", enrolled=" + filled +
                ", avgGPA=" + String.format("%.2f", courseAverageGPA()) +
                '}';
    }
}
