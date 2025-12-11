package h1;

public class H1_main {
	public static void main(String[] args) {

		Bruch b1 = new Bruch(25, 5);
		Bruch b2 = new Bruch(8, 12);
		Bruch b3 = new Bruch(4, 3);
		Bruch b4 = new Bruch(15, 9);
		Bruch b5 = new Bruch(5, 3);

		System.out.println("Vor dem Kürzen: " + b1);
		b1.shorten();
		System.out.println("Nach dem Kürzen: " + b1);

		System.out.println();

		System.out.println("Vor dem Kürzen: " + b2);
		b2.shorten();
		System.out.println("Nach dem Kürzen: " + b2);

		System.out.println("Vor dem Kürzen: " + b3);
		b3.shorten();
		System.out.println("Nach dem Kürzen: " + b3);

		System.out.println("Hat 5/3 den gleichen Wert wie 15/9?");
		System.out.println("Antwort: " + b5.hasSameValueAs(b4));
	}
}
