
package Runtime;

public class RunTime_String {

    static void checkAge(int age) {

        if (age < 18) {
            throw new RuntimeException("Age must be 18 or above");
        }

        System.out.println("Registration is complete");
    }

    public static void main(String[] args) {

        try {
            checkAge(19);
        }
        catch (RuntimeException e) {
            System.out.println(e.toString());
        }
    }
}
