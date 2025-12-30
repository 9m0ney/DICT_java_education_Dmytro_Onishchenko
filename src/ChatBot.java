package ChatBot;

import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        String dima = "MyBot";
        int birthYear = 2025;
        System.out.println("Hello! My name is " + dima + ".");
        System.out.println("I was created in " + 2025 + ".");
        System.out.println("Please, remind me your name.");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println("What a great name you have, " + name + "!");
    }
}