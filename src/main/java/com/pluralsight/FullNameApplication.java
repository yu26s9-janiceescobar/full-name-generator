package com.pluralsight;
import java.util.*;
public class FullNameApplication {

   public static String nameGenerator(String firstName, String middleName, String lastName, String suffix){
       String fullName = firstName;
       if (middleName.isEmpty() == false) // calls isEmpty built-in to see if string is empty; if string is not empty it will concatenate name
       {
            fullName += " " + middleName.charAt(0) +".";
       }
       fullName += " " + lastName;
       if (suffix.isEmpty() == false){
           fullName += ", " + suffix;
       }
       return fullName;
    }
    public static String promptForString(String text){
        Scanner scanner = new Scanner(System.in);
        System.out.print(text);
        return scanner.nextLine().trim();
    }
    public static void main(String[] args){
        System.out.println("---Name Generator---" +
                "\nPlease Enter your name");

        String firstName = promptForString("First Name: ");
        String middleName = promptForString("Middle name: ");
        String lastName = promptForString("Last name: ");
        String suffix = promptForString("Suffix: ");

        System.out.println(nameGenerator(firstName, middleName, lastName, suffix));

    }

}
