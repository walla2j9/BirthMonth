import java.util.Scanner;
class BirthMonth {
  void main() {
    Scanner in = new Scanner(System.in);
    int birthMonth = 0;
    String invalid = "";
    System.out.print("Please enter your birth month (1 - 12): ");
    if (in.hasNextInt()) {
      birthMonth = in.nextInt();
      if (birthMonth >= 1 && birthMonth <= 12) {
        System.out.println("Your birth month is: " + birthMonth);
      } else {
        System.out.println("You entered an incorrect month value: " + birthMonth);
      }
    }
  }
}