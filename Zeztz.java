import java.util.Scanner;
public class Zeztz {
  public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
   System.out.println("insert Capsem's name:");
  String capsem = input.nextLine();
  if (capsem.equals("IMPACT!")) {
    System.out.println("MEZZAMERO, MEZZAMERO!");
    System.out.println("Say the Line");
      String line = input.nextLine();
    if (line.equals("HENSHIN!")) {
      System.out.println("GOOD MORNING, RIDER! Z-Z-ZEZTZ");
    } else {
      System.out.println("WRONG LINE, TRY AGAIN!");
    }  }
  else {
    System.out.println("WRONG NAME, TRY AGAIN!"); 
  }
  input.close();
}} 