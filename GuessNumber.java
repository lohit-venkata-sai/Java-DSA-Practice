import java.util.Scanner;
import java.lang.String;
import java.lang.Math;

public class GuessNumber{
	static Scanner sc = new Scanner(System.in);
			
	public static void main(String[] args) {
		int guess_Value = (int)(Math.random()*100);
		int user_guess = 0;
		do {
			System.out.println("guess a number between 1-100");
			user_guess = sc.nextInt();
			
			if(user_guess == guess_Value) {
				System.out.println("you guessed it correct 🥳");
				break;
			}
			else if(user_guess > guess_Value) {
				System.out.println("you guessed too high, try again");
			}
			else if(user_guess < guess_Value) {
				System.out.println("you guessed too low, try again");
			}
		}while(user_guess>=0);
				
		
	}
}