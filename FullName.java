import java.util.Scanner;

public class FullName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String first = sc.next();

        System.out.print("Enter Second Name: ");
        String second = sc.next();

        System.out.println(second + " " + first);
    }
}
