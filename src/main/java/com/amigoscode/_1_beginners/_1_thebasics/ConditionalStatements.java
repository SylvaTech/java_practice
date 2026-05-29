package com.amigoscode._1_beginners._1_thebasics;

import java.security.spec.RSAOtherPrimeInfo;

/**
 * Exercise: Conditional Statements
 *
 * Learn how to control the flow of your program using if/else and switch statements.
 * Conditional statements allow your program to make decisions based on conditions.
 */
public class ConditionalStatements {

    public static void main(String[] args) {

        // TODO: 1 - Write an if statement that prints "Positive" if a number is greater than 0
        // Declare an int variable called number and assign it a positive value
        int number = 10;
        if(number >= 0){
            System.out.println("The number is Positive");
        }

        // TODO: 2 - Add an else clause to the above that prints "Not positive"
        // Change the value of number to a negative value or 0 to test both branches.
        else{
            System.out.println("The number is Not positive");
        }

        // TODO: 3 - Write an if/else if/else chain for grade classification
        // Declare an int variable called score and assign it a value (0-100).
        // If score >= 90, print "Grade: A"
        // Else if score >= 80, print "Grade: B"
        // Else if score >= 70, print "Grade: C"
        // Else print "Grade: F"
        int score = 90;
        System.out.println("------- Conditionals with If/Else ------");
        if(score >= 90){
            System.out.println("Grade: A");
        }
        else if(score >=80){
            System.out.println("Grade: B");
        }
        else if(score >= 70){
            System.out.println("Grade: C");
        }
        else{
            System.out.println("Grade: F");
        }


        // TODO: 4 - Write a switch statement for day of the week
        // Declare an int variable called day (1-7).
        // Use a switch statement to print the day name:
        //   1 -> "Monday", 2 -> "Tuesday", ... 7 -> "Sunday"
        // Include a default case for invalid values.

        System.out.println("------- Conditionals with Switch/Case --------");
        int day = 7;
        switch(day){
            case 1:
                System.out.println("The day is Monday");
                break;
            case 2:
                System.out.println("The day is Tuesday");
                break;
            case 3:
                System.out.println("The day is Wednesday");
                break;
            case 4:
                System.out.println("The day is Thursday");
                break;
            case 5:
                System.out.println("The day is Friday");
                break;
            case 6:
                System.out.println("The day is Saturday");
                break;
            case 7:
                System.out.println("The day is Sunday");
                break;
            default:
                System.out.println("invalid value, input a value from 1 to 7");
        }


        // TODO: 5 - Use a switch statement with a String
        // Declare a String variable called month (e.g., "February").
        // Use a switch statement to print the number of days in that month.
        // Handle at least 3-4 months plus a default case.

        String month = "Alada";
        switch(month) {
            case "January":
                System.out.println("The month of " + month + " has 31 days");
                break;
            case "February":
                System.out.println("The month of " + month + " has 28 days or 29 days in a leap year");
                break;
            case "March":
                System.out.println("The month of " + month + " has 31 days");
                break;
            case "April":
                System.out.println("The month of " + month + " has 30 days");
                break;
            case "May":
                System.out.println("The month of " + month + " has 31 days");
                break;
            case "June":
                System.out.println("The month of " + month + " has 30 days");
                break;
            case "July":
                System.out.println("The month of " + month + " has 31 days");
                break;
            case "August":
                System.out.println("The month of " + month + " has 31 days");
                break;
            case "September":
                System.out.println("The month of " + month + " has 30 days");
                break;
            case "October":
                System.out.println("The month of " + month + " has 31 days");
                break;
            case "November":
                System.out.println("The month of " + month + " has 30 days");
                break;
            case "December":
                System.out.println("The month of " + month + " has 31 days");
                break;
            default:
                System.out.println(month + " is not a month of the year according to the Gregorian Calendar");
                break;
        }

        // TODO: 6 - Use a switch expression (Java 14+) to return a value
        // Using the 'day' variable from above, assign the day name to a String
        // using a switch expression with arrow syntax:
        //   String dayName = switch (day) {
        //       case 1 -> "Monday";
        //       ...
        //   };
        // Print the result.


        // TODO: 7 - Write a nested if statement to check if a number is positive AND even
        // Declare an int variable called value.
        // First check if it is positive (> 0).
        //   If positive, check if it is even (value % 2 == 0).
        //     If even, print "Positive and even"
        //     Else print "Positive and odd"
        //   Else print "Not positive"

        int value = 8;

    }
}
