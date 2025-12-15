package mcruz.almata.cat;

public class Main {

	public static void main(String[] args) {
		 
		Ping ping = new Ping();
		Pong pong = new Pong();
		
		ping.start();
		pong.start();
		
		System.out.println("Revisado para la docuemntacion final en Git");
		
		
		
	}

}
