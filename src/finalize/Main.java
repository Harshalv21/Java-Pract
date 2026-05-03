package finalize;


class Emp{
	String name;
	int id;
	public Emp(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + "]";
	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize method");
	}
}
public class Main {
public static void main(String[] args) throws Throwable {
	Emp e=new Emp("Harshal", 21);
	e.finalize();
	e=null;
}
}
