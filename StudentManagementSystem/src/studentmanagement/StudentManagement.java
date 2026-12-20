package studentmanagement;

public class StudentManagement {

    public static void main(String[] args) {

        String name = "Saraswathi";
        int rollNumber = 101;
        int age = 20;

        int java = 90;
        int python = 85;
        int sql = 95;

        int total = java + python + sql;
        double average = total / 3.0;

        System.out.println("===== STUDENT DETAILS =====");

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Age: " + age);

        System.out.println("===== MARKS DETAILS =====");

        System.out.println("Java: " + java);
        System.out.println("Python: " + python);
        System.out.println("SQL: " + sql);

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        if (average >= 90) {
            System.out.println("Grade: A");
        } else if (average >= 75) {
            System.out.println("Grade: B");
        } else if (average >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
    }
}

