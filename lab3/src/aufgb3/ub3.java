package aufgb3;
import java.io.IOException;
public class ub3 {
	static class A {
		void method() throws IOException {
		System.out.println("A");
		}
		}
		static class B extends A {
		void method() throws NullPointerException {
		System.out.println("B");
		}
		}
		public static void main(String[] args) throws Exception {
		A obj = new B();
		obj.method();
		}
}

