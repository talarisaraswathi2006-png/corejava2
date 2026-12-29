package svpe;
interface Calculator1{
int multiply(int a, int b);
}
public class WithoutCurlybraces {
	public static void main(String[] args) {
		Calculator1 c=(a,b)-> a*b;
		System.out.println(c.multiply(10,10));
	}

}
