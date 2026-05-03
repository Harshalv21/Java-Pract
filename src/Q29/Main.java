package Q29;

class MyRunnable implements Runnable{

	@Override
	public void run() {
		System.out.println("MyRunnable ruuning: "+Thread.currentThread().getName());
		
	}
	
}
public class Main {
	public static void main(String[] args) {
		Thread t2=new Thread(new MyRunnable());
		t2.start();
	}
}
