package Q12;


class Parent{
	String name="parent";
	public Parent() {
		System.out.println("Parent Constructor");
	}
	public void show() {
		System.out.println("Parent Method");
	}
}
class Child extends Parent{
	String name="child";
	
	public Child() {
		super();
		System.out.println("child constructor");
	}
	public void display() {
		System.out.println(super.name);
		System.out.println(this.name);
	}
}
public class Main {
public static void main(String[] args) {
	Child c=new Child();
	c.display();
}
}
