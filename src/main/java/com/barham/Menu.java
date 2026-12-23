package com.barham;

import java.util.ArrayList;

public class Menu {

    Library library = new Library();
public void displayMenu(ArrayList<Book> books , ArrayList<Member> members) {

        boolean running = true;
        while(running){

        System.out.println("========================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");

        System.out.println("\nBOOK MANAGEMENT");
        System.out.println("[1] Add Book");
        System.out.println("[2] Search Book by ID");
        System.out.println("[3] Search Book by Name");
        System.out.println("[4] Display All Books");
        System.out.println("[5] Update Book");
        System.out.println("[6] Delete Book");

        System.out.println("\nMEMBER MANAGEMENT");
        System.out.println("[7] Add Member");
        System.out.println("[8] Search Member by ID");
        System.out.println("[9] Search Member by Name");
        System.out.println("[10] Display All Members");
        System.out.println("[11] Update Member");
        System.out.println("[12] Delete Member");

        System.out.println("\n[0] Exit");

        System.out.println("----------------------------------------");


        int choice = Integer.parseInt(IO.readln("Enter your choice: "));

        switch (choice) {
            case 0 -> {
                IO.println("Goodbye!");
                running = false;
                break;
            }
            case 1 -> library.addBook(books);
            case 2 -> library.searchBookById(books);
            case 3 -> library.searchBooksByTitle(books);
            case 4 -> library.displayBooks(books);
            case 5 -> library.updateBookById(books);
            case 6 -> library.deleteBookById(books);
            case 7 -> library.addMember(members);
            case 8 -> library.searchMemberById(members);
            case 9 -> library.searchMembersByName(members);
            case 10 -> library.displayMembers(members);
            case 11 -> library.updateMemberById(members);
            case 12 -> library.deleteMemberById(members);
            default -> {
                IO.println("Invalid choice! Please try again.");
            }
        }


    }
}


}