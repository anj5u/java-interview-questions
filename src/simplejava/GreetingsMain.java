package simplejava;

public class GreetingsMain {
	public static void main (String[]args) {
		Greetings gr =new Greetings();
		gr.m1();
		String s=gr.m2();
		System.out.println(s);
		gr.m3("john");
	String sr=gr.m4("anjana")	;
	System.out.println(sr);
	}

}
