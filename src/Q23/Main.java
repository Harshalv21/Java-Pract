package Q23;

class Add{
	String add1;
	String add2;
	public Add(String add1, String add2) {
		super();
		this.add1 = add1;
		this.add2 = add2;
	}
	@Override
	public String toString() {
		return "Add [add1=" + add1 + ", add2=" + add2 + "]";
	}
	
}
class Hobbies{
	String h1;
	String h2;
	public Hobbies(String h1, String h2) {
		super();
		this.h1 = h1;
		this.h2 = h2;
	}
	@Override
	public String toString() {
		return "Hobbies [h1=" + h1 + ", h2=" + h2 + "]";
	}
	
}
class Emp{
	String name;
	int id;
	Add add;
	Hobbies hobbies;
	public Emp(String name, int id, Add add, Hobbies hobbies) {
		super();
		this.name = name;
		this.id = id;
		this.add = add;
		this.hobbies = hobbies;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", add=" + add + ", hobbies=" + hobbies + "]";
	}
	
}
public class Main {
public static void main(String[] args) {
	Add a=new Add("Mumbai", "Thane");
	Hobbies hobbies=new Hobbies("cricket", "Bat");
	
	Emp e=new Emp("Harshal", 21,a,hobbies);
	System.out.println(e);
}
}
