package edu.starter;

import java.util.Scanner;

public class CharacterFactory{
    static Character createCharacter(String name){
        System.out.println("Choose " + name + "'s class: ");
        System.out.println("1) Fighter");
        System.out.println("2) Assassin");
        System.out.println("3) Guardian");
        
        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine();
        Character character;
        switch(choice){
            case "1":
                character = new Fighter(name);
                break;
        
            case "2":
                character = new Assassin(name);
                break;

            case "3":
                character = new Guardian(name);
                break;
            default:
                System.out.println("Please enter one of the following option's number only!");
                character = createCharacter(name);
        }
        return character;
    }
}

