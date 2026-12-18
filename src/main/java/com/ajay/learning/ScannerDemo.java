package com.ajay.learning;
import java.util.Scanner;

public class ScannerDemo {
    static void main(String[] args) {

   /* Scanner scanner = new Scanner(System.in);

    System.out.print("Enter your age: ");
    int age = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter your name: ");
    String name = scanner.nextLine();

    System.out.println("Entered name is : " + name);
    System.out.println("You are " + age + " years old !");

    scanner.close();*/
    //ScannerDemo.madLibGame();

        ScannerDemo sd = new ScannerDemo();
        sd.madLibGame();
    }

    public void madLibGame() {
        Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun;
        String adjective2;
        String verb;
        String adjective3;

        System.out.print("Enter an adjective (description): ");
        adjective1 = scanner.nextLine();
        System.out.print("Enter an name (animal or person): ");
        noun = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adjective2 = scanner.nextLine();
        System.out.print("Enter an verb ending with 'ing' (action): ");
        verb = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adjective3 = scanner.nextLine();

        System.out.println("\nToday I went to a " + adjective1 + " museum");
        System.out.println("In there I met "+ noun + ".");
        System.out.println(noun + " was " + adjective2 + " and " + verb + "!");
        System.out.println("I was " + adjective3 + "!");

        scanner.close();
    }
}