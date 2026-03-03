package Lab1;

import java.util.Scanner;
public class MovieDriver {
	public static void main(String[]args) {
		Scanner kb = new Scanner(System.in);
		Movie m1 = new Movie();
		
		System.out.println("Please enter movie name: ");
		String movieName = kb.nextLine();
		m1.setTitle(movieName);
		
		System.out.println("Enter rating of the movie : ");
		String movieRating = kb.nextLine();
		m1.setRating(movieRating);
		
		System.out.println("enter the number of tickets sold for this moive: ");
		int ticketSold = kb.nextInt();
		m1.setSoldTickets(ticketSold);
		
		System.out.println(m1.toString());
		System.out.println("Good bye!");
	}
	
}
