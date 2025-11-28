import java.util.Scanner;

public class prog2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter size of array: ");
            int size = sc.nextInt();

            int[] arr = new int[size];   // may throw NegativeArraySizeException
            System.out.println("Array created successfully!");
            
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Array size cannot be negative!");
        }
        sc.close();
    }
}
