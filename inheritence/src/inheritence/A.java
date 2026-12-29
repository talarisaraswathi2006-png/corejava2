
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

	public void stop() {
		// TODO Auto-generated method stub
		
	}

	public void dance() {
		// TODO Auto-generated method stub
		
	}

}
