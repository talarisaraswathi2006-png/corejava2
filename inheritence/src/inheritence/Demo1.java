
package inheritence;

class a {

    void run() {
        System.out.println("running");
    }

}

class b extends a {

    void stop() {
        System.out.println("stopped");
    }

}

class c extends b {

    void dance() {
        System.out.println("dancing");
    }

}

public class Demo1 {

    public static void main(String[] args) {

        C c = new C();

        c.run();

        c.stop();

        c.dance();

    }

}
