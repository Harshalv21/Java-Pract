package Q10;

import java.util.Objects;

class Emp implements Cloneable{
	int id;
	String name;
	
	public Emp(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Emp other = (Emp) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	@Override
	protected void finalize() throws Throwable {

		System.out.println("Object Is Present");
	}
	
}

public class Main {
public static void main(String[] args) throws Throwable {
	Emp e=new Emp(1, "tim");
	Emp e2=(Emp) e.clone();
	e.finalize();
	System.out.println(e.equals(e2));
	
	System.out.println(e==e2);
}
}
