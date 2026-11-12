package com.ajay.learning;

public class ConditionalDemo {
    public static void main(String[] args){
        /*int number = 0;
        if (number>0) {
            System.out.println("Number "+number+" is positive");
        } else if (number<0) {
            System.out.println("Number "+number+" is negative");
        }
        else {
            System.out.println("Number "+number+" is zero");
        }*/

        //ConditionalDemo.marksToGrade();

        //ConditionalDemo.checkLogin();

        ConditionalDemo.simpleCalculator();
    }

    public static void marksToGrade(){
        int marks = 100;
        if (marks > 100 || marks < 0){
            System.out.println("Invalid marks");
        } else if (marks>=90) {
            System.out.println("Grade acquired: A");
        }else if (marks>=80) {
            System.out.println("Grade acquired: B");
        }else if (marks>=70) {
            System.out.println("Grade acquired: C");
        }else if (marks>=60) {
            System.out.println("Grade acquired: D");
        }else{
            System.out.println("Marks below passing criteria. You Failed");
        }
    }

    public static void checkLogin(){
        String username = "ajay";
        String password = "java123";
        boolean accountActive = true;

        if (username.equals("ajay")){
            if (password.equals("java123")){
                if (accountActive){
                    System.out.println("Login Successful !");
                }else {
                    System.out.println("Account Inactive");
                }
            }else {
                System.out.println("Invalid Password !");
            }

        }else {
            System.out.println("Invalid Username !");
        }
    }

    public static void simpleCalculator(){
        int a=20;
        int b=5;
        char operator = '%';

        switch(operator){
            case '+':
                System.out.println("Performing addition");
                System.out.println("Result for Arithmetic Operation is: "+(a+b));
                break;
            case '-':
                System.out.println("Performing subtraction");
                System.out.println("Result for Arithmetic Operation is: "+(a-b));
                break;
            case '*':
                System.out.println("Performing multiplication");
                System.out.println("Result for Arithmetic Operation is: "+(a*b));
                break;
            case '/':
                System.out.println("Performing division");
                if (b == 0){
                    System.out.println("Cannot divide by Zero !");
                }else {
                    System.out.println("Result for Arithmetic Operation is: "+(a/b));
                }
                break;
            case '%':
                System.out.println("Returning Reminder (Modulus)");
                System.out.println("Result for Arithmetic Operation is: "+(a%b));
                break;
            default:
                System.out.println("Invalid Operator ; (");
                break;
        }
    }
}
