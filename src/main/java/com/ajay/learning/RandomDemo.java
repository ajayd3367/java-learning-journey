package com.ajay.learning;
import java.util.Random;

public class RandomDemo {
    public static void main (String[] args){
        Random random = new Random();

        int num1;
        double num2;
        boolean coinToss;

        num1 = random.nextInt(1, 7);
        num2 = random.nextDouble(2, 5);
        coinToss = random.nextBoolean();

        System.out.println("Random Int: " + num1);
        System.out.println("Random Double: " + num2);
        System.out.println("Is it Head: " + coinToss);
    }

}
