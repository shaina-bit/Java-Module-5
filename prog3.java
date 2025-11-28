import java.util.Scanner;

public class prog3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        try {
            String firstThree = name.substring(0, 3); // may throw StringIndexOutOfBoundsException
            int num = Integer.parseInt(firstThree);   // may throw NumberFormatException
            System.out.println("Converted number = " + num);

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Name must have at least 3 characters.");
        } catch (NumberFormatException e) {
            System.out.println("Error: First three characters cannot be converted to an integer.");
        }
        sc.close();
    }
}
