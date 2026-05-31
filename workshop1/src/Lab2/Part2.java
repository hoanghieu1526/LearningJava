package Lab2;

import java.util.Scanner;

public class Part2 {
    public static void main(String[] args) {
        boolean cont = false;
        do {
            try {
                String pattern = "SE\\d{3}";
                Scanner sc = new Scanner(System.in);
                System.out.print("Input the string: ");
                String s = sc.nextLine();
                if (!s.matches(pattern))
                    throw new Exception();
                System.out.println("The string is " + s);
                cont = false;
            } catch (Exception e) {
                System.out.println("The string is invalid");
                cont = true;
            }
        } while (cont);
    }
}
