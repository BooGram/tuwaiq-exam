import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /*
        Question 1:
         */

        System.out.println("Enter your first number");
        int number1 = input.nextInt();
        System.out.println("Enter your second number");
        int number2 = input.nextInt();
        System.out.println("Enter your third number");
        int number3 = input.nextInt();

        if (number1 >= number2 && number1 >= number3) {
            System.out.println(number1 + " is the largest number");
        } else if (number2 >= number1 && number2 >= number3) {
            System.out.println(number2 + " is the largest number");
        } else if (number3 >= number2 && number3 >= number1) {
            System.out.println(number3 + " is the largest number");
        }
        //There's shorter solution using for-loop and then compare it with the previous number,
        //but I believe this solution is more Friendly user

            /*
             Question 2:
             */
//        System.out.println("Enter your string: ");
//        String word = input.nextLine();
//        System.out.println("Enter your number: ");
//        int number = input.nextInt();
//
//        System.out.println("The character at the given index is: ");
//        System.out.println(word.charAt(number));

        /*
        Question 3:
         */
//        System.out.println("Enter your number to sum (insert '0' to stop program)");
//        int number = input.nextInt();
//        int total = 0;
//
//        while (number != 0) {
//            total = total + number;
//            number = input.nextInt();
//
//        }
//        System.out.println("the total sum is: " + total);

        /*
        Question 4:
         */
//        int[] array1 = {10, -21, 30, 31, -25};
//        for (int i = 0; i < array1.length; i++) {
//
//            if (array1[i] > 0) {
//                System.out.println(array1[i] + " is positive number");
//            } else if (array1[i] < 0) {
//                System.out.println(array1[i] + " is negative number");
//            }
//        }

        /*
        Question 5:
         */

//        String[] arrayString = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};
//        int firstWord = arrayString[0].length();
//        String shortestWord = "";
//
//        for (int i = 0; i < arrayString.length; i++) {
//            if (arrayString[i].length() < firstWord) {
//                shortestWord = arrayString[i];
//            }
//        }
//        System.out.println(shortestWord);


    }
}