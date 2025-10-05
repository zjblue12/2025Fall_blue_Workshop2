package org.example;

import java.util.Scanner;

//This template is to help you know where certain code should live
//This is to help you along if you're stuck
public class Main {
    public static void main(String[] args) {
        //You'll need an array of 20 books, put it here
        Book[] books = new Book[] {
                new Book(1, "978-0547928227", "The Hobbit"),                  // Fantasy
                new Book(2, "978-0553573404", "A Game of Thrones"),           // Fantasy
                new Book(3, "978-0062315007", "The Alchemist"),               // Fantasy / Adventure
                new Book(4, "978-0261103573", "The Fellowship of the Ring"),  // Fantasy
                new Book(5, "978-0441172719", "Dune"),                        // Sci-Fi
                new Book(6, "978-0765311788", "Old Man's War"),               // Sci-Fi
                new Book(7, "978-0345339706", "Ender's Game"),                // Sci-Fi
                new Book(8, "978-0345453747", "I, Robot"),                    // Sci-Fi
                new Book(9, "978-0451457998", "Neuromancer"),                 // Sci-Fi
                new Book(10, "978-1982137274", "The Silent Patient"),         // Thriller
                new Book(11, "978-0062472106", "Behind Closed Doors"),        // Thriller
                new Book(12, "978-0063080133", "Verity"),                     // Thriller
                new Book(13, "978-0307474278", "Gone Girl"),                  // Thriller
                new Book(14, "978-1250767546", "The Guest List"),             // Thriller
                new Book(15, "978-0553573428", "A Clash of Kings"),           // Fantasy
                new Book(16, "978-0765377067", "The Way of Kings"),           // Fantasy
                new Book(17, "978-0765326355", "Mistborn: The Final Empire"), // Fantasy
                new Book(18, "978-0345523023", "Ready Player One"),           // Sci-Fi
                new Book(19, "978-0307588371", "The Girl with the Dragon Tattoo"), // Thriller
                new Book(20, "978-1984822178", "Project Hail Mary")           // Sci-Fi
        };


        //You'll need a scanner to take in user input. Make one.
        Scanner scanner = new Scanner(System.in);

        //You'll need a menu. A while(true) loop will be helpful

        while (true){
            System.out.println("Welcome to the library how can I help you?");
            System.out.println("1) View currently available books");
            System.out.println("2) View checked out books");
            System.out.println("3) Check out book");
            System.out.println("4) Check in book");
            System.out.println("5) Exit");
            String userInput = scanner.nextLine();

            //Based on what they type, make a switch case to handle it
            //Be sure they can exit the program!
            switch (userInput){
                case "1":
                    System.out.println("Here's all of our available books");
                    //Use a for loop and sout to print all the book titles
                    for (Book book: books){
                        //Use if statements to filter out books that are checkedin/out
                        if (book.isCheckedIn()){
                            System.out.println(book);
                        }
                    }
                    break;

                case "2":
                    System.out.println("Here's the currently checked out books");
                    for (Book book: books){
                        if (book.isCheckedIn() == false){
                            System.out.println(book);
                        }
                    }
                    break;

                case "3":
                    System.out.println("please enter the book ID to check out");
                    int checkOutId = scanner.nextInt();
                    scanner.nextLine();
                    for (Book book: books){
                        if (book.getId() == checkOutId){
                            System.out.println("Enter your name");
                            String name = scanner.nextLine();
                            book.checkOut(name);
                            break;
                        }
                    }
                    break;

                case "4":
                    System.out.println("Please enter the book ID to check in");
                    int checkInId = scanner.nextInt();
                    scanner.nextLine();
                    for (Book book: books){
                        if (book.getId() == checkInId){
                            System.out.println("Enter your name");
                            String name = scanner.nextLine();
                            book.checkIn(name);
                            break;
                        }
                    }
                    break;

                case "5":
                    System.out.println("Have a good day!");
                    System.exit(0);

                default:
                    System.out.println("Please enter 1, 2, 3, 4, or 5");
            }
        }

        //You will call the checkIn() and checkOut() methods
        //If the user wants to check in or out
        //Remember if they check out you must ask for their name!
        //example: book.checkOut(name) or book.checkIn()
    }


}