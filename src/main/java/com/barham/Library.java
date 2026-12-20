package com.barham;

import java.util.ArrayList;

public class Library {

    public void searchBookByID(ArrayList<Book> books){


        int bookId = Integer.parseInt(IO.readln("Enter book ID: "));

        boolean foundId = false;

        for (Book book : books) {
            if (bookId == book.getId()) {
                System.out.println("The book was found");
                System.out.println("ID:         " + book.getId());
                System.out.println("Title:      " + book.getTitle());
                System.out.println("Author:     " + book.getAuthor());
                System.out.println("ISBN:       " + book.getIsbn());
                System.out.println("Available:  " + book.isAvailable());
                foundId = true;
                break;
            }

        }

        if(!foundId){
            System.out.println("The book was not found");
        }

    }


    public void searchBookByTitle(ArrayList<Book> books){

       String bookTitle = IO.readln("Book's title: ");

        boolean foundBook = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(bookTitle.toLowerCase())) {
                System.out.println("The book was found");
                System.out.println("ID:         " + book.getId());
                System.out.println("Title:      " + book.getTitle());
                System.out.println("Author:     " + book.getAuthor());
                System.out.println("ISBN:       " + book.getIsbn());
                System.out.println("Available:  " + book.isAvailable());
                foundBook = true;
            }

        }

        if(!foundBook){
            System.out.println("The book was not found");
        }

    }


    public void deleteBookByID(ArrayList<Book> books){

        int bookId = Integer.parseInt(IO.readln("Enter book ID: "));

        boolean foundBook = false;

        for(Book book : books){
            if(bookId == book.getId()){
                books.remove(book);
                IO.println("Book was deleted successfully");
                foundBook = true;
                break;
            }
        }

        if(!foundBook){
            IO.println("Book was not found\nYou can not delete book");
        }

    }


}