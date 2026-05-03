package Q8;

class Acc{
	public void cal(double salary) {
		System.out.println("Acc "+salary);
	}
	public void cal(double salary,double bonus) {
		System.out.println("Acc with bonus "+(salary+bonus));
	}
	public void cal(double salary,double bonus,double tax) {
		System.out.println("Acc with bonus and tax"+ (salary+ bonus-tax));
	}
}
class Emp extends Acc{
	@Override
	public void cal(double salary) {
		System.out.println("Acc "+salary);	
	}
	@Override
	public void cal(double salary, double bonus) {
		System.out.println("Acc with bonus "+(salary+bonus));
	}
	@Override
	public void cal(double salary, double bonus, double tax) {
		System.out.println("Acc with bonus and tax"+ (salary+ bonus-tax));
	}
}
public class Main {
public static void main(String[] args) {
	Acc a=new Acc();
	a.cal(20000);
	a.cal(20000, 5000);
	a.cal(20000, 5000,900);
	
	Emp e=new Emp();

	e.cal(10000);
	e.cal(10000, 5000);
	e.cal(10000, 5000,900);
}
}
