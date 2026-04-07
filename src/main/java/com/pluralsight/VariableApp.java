package com.pluralsight;

public class VariableApp {
    public static void main(String[] args) {
        // Question 1:

// declare variables here
String color = "purple";
int yearjoined = 2026;
char letter = 'I';
boolean isCurrent = false;
String message = "Whats up";

int daysofweek = 7;
float priceofCoffee = 4.99f;
char myfavletter = 'A';
boolean isitRaining = true;

// then code solution

// then use System.out.println() to display results
System.out.println(color);
System.out.println(yearjoined);
System.out.println(letter);
System.out.println(isCurrent);
System.out.println(message);
System.out.println("Out of the " + daysofweek + " days there is it is " + isitRaining + " that it has been raining six out of the " + daysofweek + " including today. However I bought a necklace with the letter " +
        myfavletter + " plus a coffee that was only " + priceofCoffee + " so I feel better."
         );
// ex: System.out.println("The answer is " + answer);

// REPEAT FOR NEXT EXERCISE
    }
}
