package Q19;

class A{
	public A get() {
		return this;
	}
}
class B extends A{
	public B get() {
		return this;
	}
	void message() {
		System.out.println("Hello from B");
	}
}
public class Main {
public static void main(String[] args) {
	B b=new B();
	b.get().message();
	
}
}
