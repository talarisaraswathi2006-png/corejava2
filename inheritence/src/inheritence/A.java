
package inheritence;

class A {

    void run() {
        System.out.println("running");
    }

}

class B extends A {

    void run() {
        System.out.println("dog is running");
    }

    void stop() {
        System.out.println("stopped");
    }

}

class C extends A {

}

public class Demo1 {

    public static void main(String[] args) {

        B b = new B();

        b.run();

        b.stop();

    }

}
