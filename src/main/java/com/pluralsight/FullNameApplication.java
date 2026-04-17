package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("First name: ");
        String firstName = input.next();
        input.nextLine();

        System.out.print("Middle initial: ");
        String middleInitial = input.nextLine();


        System.out.print("Last name: ");
        String lastName = input.next();
        input.nextLine();

        System.out.print("Suffix: ");
        String suffix = input.nextLine();

        String fullName;

        if (middleInitial.isEmpty()){
            fullName = firstName + " "  + lastName + " " + suffix;
        } else if (suffix.isEmpty()){
            fullName = firstName + " " + middleInitial+ " "  + lastName;
        }
        else {
            fullName = firstName + " " + middleInitial + " " + lastName + ", " + suffix;
        }


        System.out.println(fullName);

    }
}


