package com.ajay.learning;
import java.util.Scanner;

public class MathClassDemo {
    public static void main(String[] args){

        System.out.println("Value of pie is: " + Math.PI);
        System.out.println("Value of Euler's Number is: " + Math.E);

        MathClassDemo mathClassDemo = new MathClassDemo();
        //mathClassDemo.findHypotenuse();
        mathClassDemo.workCircle();
    }

    public void findHypotenuse (){
        Scanner scanner = new Scanner(System.in);

        double a, b, c;

        System.out.print("Enter side A: ");
        a = scanner.nextDouble();

        System.out.print("Enter side B: ");
        b = scanner.nextDouble();

        System.out.println("Side A: " + a);
        System.out.println("Side B: " + b);


        // Find the hypotenuse = (a2 + b2 = c2)

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.println("Hypotenuse is: " + c);

        scanner.close();

    }

    public void workCircle (){
        //Circumference = 2*Pie*r
        //area = Pi * R2

        Scanner scanner2 = new Scanner(System.in);

        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the raidus: ");
        radius = scanner2.nextDouble();

        circumference = 2 * Math.PI * radius;
        System.out.printf("Circumference is: %.2fcm\n" , circumference);

        area = Math.PI * Math.pow(radius, 2);
        System.out.printf("Area of circle is: %.2fcm²\n" , area);

        volume = (4.0 /3.0) * Math.PI * Math.pow(radius, 3) ;
        System.out.printf("Volume of the sphere is: %.2fcm³\n" , volume);

        scanner2.close();
    }
}
