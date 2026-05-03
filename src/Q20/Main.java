package Q20;

public class Main {
public static int divide(int n1,int n2)throws ArithmeticException {
	return n1/n2;
	
}
public static void cal(int num1,int num2,String operation)throws ArithmeticException{
	if(operation.equals("/")) {
		int result=divide(num1,num2);
		System.out.println(result);
	}
}
public static void main(String[] args) {
	try {
		cal(20, 11, "*");
	} catch (ArithmeticException e) {
		System.out.println(e);
	}
}
}
