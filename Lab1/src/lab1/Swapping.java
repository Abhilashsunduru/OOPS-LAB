package prgs;
import java.util.Scanner;
public class Swap {
 public static void main(String[] args) {
  int jerry_bag;
  Scanner scan = new Scanner(System.in);
  System.out.println("Enter the jerry bag apples: ");
  jerry_bag = scan.nextInt();
  System.out.println("Enter the tom bag apples: ");
  int tom_bag = scan.nextInt();
  System.out.println("Before swapping the bags:");
  System.out.println("jerry bag apples " + jerry_bag);
  System.out.println("tom bag apples " + tom_bag);
  int temp;
  temp = jerry_bag;
  jerry_bag = tom_bag;
  tom_bag = temp;
  System.out.println("After swapping the bags:");
  System.out.println("jerry bag apples " + jerry_bag);
  System.out.println("tom bag apples " + tom_bag);
 }

}  