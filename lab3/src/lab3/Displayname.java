package lab3;
import java.util.Scanner;


public class Displayname {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		  String name = sc.nextLine();
		  
		  for(int i = 0; i < name.length(); i++) {
		   System.out.println(name.charAt(i));
		  }
		// TODO Auto-generated method stub

	}

}
