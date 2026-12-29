package Stream_methods;
import java.util.function.Consumer;
public class Consumer_method {
	public static void display(String name) {
		System.out.println(name);
	}
	public static void main(String[] args) {
		Consumer<String> c = Consumer_method::display;
		c.accept("java");
	}

}
