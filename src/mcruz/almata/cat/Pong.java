package mcruz.almata.cat;

public class Pong extends Thread {

	
	public void run() {
		for(int i=0; i<=3000; i++) {
			System.out.println(i + " Pong");
		}
	}
	
}
