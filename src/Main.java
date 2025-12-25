public class Main {


    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) return null;

        Student best = null;
        for (Student st : arr) {
            if (st == null) continue;
            if (best == null || st.getGpa() > best.getGpa()) {
                best = st;
            }
        }
        return best;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) return 0;

        int count = 0;
        for (Student st : arr) {
            if (st != null && st.isHonors()) count++;
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) return 0;

        int total = 0;
        for (Student st : arr) {
            if (st != null) total += st.getCredits();
        }
        return total;
    }

    public static void main(String[] args) {

        Student s1 = new Student("Abay Farabi", "S001", "Software Engineering");
        Student s2 = new Student("Taiteliev Ersaiyn", "S002", "Software Engineering");
        Student s3 = new Student("Ansar Oralbai", "S003", "Software Engineering");
        Student s4 = new Student("Anehbek Sanzhar", "S004", "Software Engineering");
        Student s5 = new Student("Azat Erzhan", "S005", "Software Engineering");


        s1.updateGPA(3.8); s1.addCredits(45);
        s2.updateGPA(3.2); s2.addCredits(60);
        s3.updateGPA(3.9); s3.addCredits(30);
        s4.updateGPA(2.7); s4.addCredits(75);
        s5.updateGPA(3.5); s5.addCredits(15);


        System.out.println(" Students ");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);


        Student[] group = {s1, s2, s3, s4, s5};

        Student top = getTopStudent(group);
        int honorsCount = countHonors(group);
        int creditsSum = totalCredits(group);

        System.out.println("\n Array Processing ");
        System.out.println("Top GPA student: " + (top == null ? "None" : top.getName() + " (" + top.getGpa() + ")"));
        System.out.println("Honors students count: " + honorsCount);
        System.out.println("Total credits earned: " + creditsSum);


        Course course = new Course("OOP with Java", "Dr. A. Teacher", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);


        System.out.println("\n Course ");
        System.out.println(course);

        Student mostCredits = course.highestCreditStudent();
        System.out.println("Highest credit student: " + (mostCredits == null ? "None" : mostCredits.getName() + " (" + mostCredits.getCredits() + " credits)"));
        System.out.println("Course average GPA: " + String.format("%.2f", course.courseAverageGPA()));
    }
}
