package Lab1;

import java.util.Scanner;

public class Part3 {
    public static void main(String[] args) {
        String[] list = new String[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the list of names:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Name " + (i + 1) + ": ");
            list[i] = sc.nextLine();
        }
        System.out.println("\nList of names in uppercase:");
        for (int i = 0; i < 10; i++) {
            System.out.println(list[i].toUpperCase());
        }
    }
}
