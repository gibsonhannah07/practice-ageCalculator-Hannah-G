package org.example;
import java.util.Scanner; //reads the input typed//

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // allows the program to read the users age from input//

        System.out.print("Please enter your age to learn how many years until you turn 100: ");
        int age = scanner.nextInt();
        //prints question and gets number answer//

        int yearsUntil100 = 100 - age;

        System.out.println("You have " + yearsUntil100 + " years until you turn 100!");
        //prints out sentence//
        scanner.close();

    }
}
