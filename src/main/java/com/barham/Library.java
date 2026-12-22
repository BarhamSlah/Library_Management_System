package com.barham;

import java.util.ArrayList;

public class Library {

        public void addBook(ArrayList<Book> books) {

        String bookTitle = IO.readln("Enter book's title ");
        String bookAuthor = IO.readln("Enter book's author ");
        String bookIsbn = IO.readln("Enter book's ISBN ");

        int lastBookId = 0;

        for (Book book : books) {
            if (book.getId() > lastBookId) {
                lastBookId = book.getId();
            }

            if(bookIsbn.equalsIgnoreCase(book.getISBN())){
                IO.println("A book with this ISBN already exists. Please enter a different ISBN.");
                return;

            }


        }

        lastBookId++;

        Book book = new Book(lastBookId, bookTitle, bookAuthor, bookIsbn);
        books.add(book);



    }

    public void displayBooks(ArrayList<Book> books) {

        for (Book book : books) {
            System.out.println("-------------------------");
            System.out.println("ID: " + book.getId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("ISBN: " + book.getISBN());
            System.out.println("Available: " + book.isAvailable());
        }

        System.out.println("-------------------------");
    }

    public void searchBookById(ArrayList<Book> books){


        int bookId = Integer.parseInt(IO.readln("Enter book ID: "));

        boolean foundId = false;

        for (Book book : books) {
            if (bookId == book.getId()) {
                System.out.println("The book was found");
                System.out.println("ID:         " + book.getId());
                System.out.println("Title:      " + book.getTitle());
                System.out.println("Author:     " + book.getAuthor());
                System.out.println("ISBN:       " + book.getISBN());
                System.out.println("Available:  " + book.isAvailable());
                foundId = true;
                break;
            }

        }

        if(!foundId){
            System.out.println("The book was not found");
        }

    }


    public void searchBooksByTitle(ArrayList<Book> books){

       String bookTitle = IO.readln("Book's title: ");

        boolean foundBook = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(bookTitle.toLowerCase())) {
                System.out.println("The book was found");
                System.out.println("ID:         " + book.getId());
                System.out.println("Title:      " + book.getTitle());
                System.out.println("Author:     " + book.getAuthor());
                System.out.println("ISBN:       " + book.getISBN());
                System.out.println("Available:  " + book.isAvailable());
                foundBook = true;
            }

        }

        if(!foundBook){
            System.out.println("The book was not found");
        }

    }


    public void updateBookById(ArrayList<Book> books){

        boolean foundBook = false;
        int bookId = Integer.parseInt(IO.readln("Enter book ID: "));

        for(Book book : books){
            if(bookId == book.getId()){
            IO.println("Book was found ");
            String bookTitle = IO.readln("Enter book's title ");
            String bookAuthor = IO.readln("Enter book's author ");
            String bookISBN = IO.readln("Enter book's ISBN ");
            book.setTitle(bookTitle);
            book.setAuthor(bookAuthor);
            book.setISBN(bookISBN);
            IO.println("Updated book information:");
            IO.println("Title: " + book.getTitle());
            IO.println("Author: " + book.getAuthor());
            IO.println("ISBN: " + book.getISBN());
            foundBook = true;
            break;
            }
        }

        if(!foundBook){
            IO.println("Book was not found\nYou can not update book's info");
        }
    }


    public void deleteBookById(ArrayList<Book> books){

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

    public void addMember(ArrayList<Member> members){

        int lastMemberId = 0;

        for (Member member : members) {
            if (member.getId() > lastMemberId) {
                lastMemberId = member.getId();
            }
        }
        int id = 1;
        id += lastMemberId;

        String memberName = IO.readln("Enter member's name ");

        String memberPhone = IO.readln("Enter member's phone: ");

        String memberEmail = IO.readln("Enter member's email: ");


        Member member = new Member(id , memberName , memberPhone , memberEmail);
        members.add(member);


    }


    public void displayMembers(ArrayList<Member> members){

        for(Member member : members){
            System.out.println("--------------------------------");
            System.out.println("         MEMBER DETAILS         ");
            System.out.println("--------------------------------");
            System.out.println("ID:         " + member.getId());
            System.out.println("Name:       " + member.getName());
            System.out.println("Phone:      " + member.getPhone());
            System.out.println("Email:      " + member.getEmail());
            System.out.println("--------------------------------");
        }

    }


    public void searchMembersByName(ArrayList<Member> members) {

        String name = IO.readln("Write name that you search for ");

        boolean foundName = false;

        for (Member member : members) {
            if (name.equalsIgnoreCase(member.getName())) {
                IO.println("----------------------------------------");
                IO.println("             MEMBER FOUND               ");
                IO.println("----------------------------------------");
                IO.println("Member ID:    " + member.getId());
                IO.println("Name:         " + member.getName());
                IO.println("Email:        " + member.getEmail());
                IO.println("Phone:        " + member.getPhone());
                IO.println("----------------------------------------");
                foundName = true;
                break;
            }

        }

        if(!foundName){
            IO.println("Member was not found");
        }

    }


    public void searchMemberById(ArrayList<Member> members) {

        int memberId = Integer.parseInt(IO.readln("Enter member ID: "));

        boolean foundID = false;

        for (Member member : members) {
            if (memberId == member.getId()) {
                IO.println("----------------------------------------");
                IO.println("             MEMBER FOUND               ");
                IO.println("----------------------------------------");
                IO.println("Member ID:    " + member.getId());
                IO.println("Name:         " + member.getName());
                IO.println("Email:        " + member.getEmail());
                IO.println("Phone:        " + member.getPhone());
                IO.println("----------------------------------------");
                foundID = true;
                break;
            }

        }

        if(!foundID){
            IO.println("Member was not found");
        }

    }


    public void updateMemberById(ArrayList<Member> members){

        int memberId = Integer.parseInt(IO.readln("Enter member ID: "));

        boolean memberFound = false;

        for(Member member : members){
            if(memberId == member.getId()){
                String phoneNumber = IO.readln("Enter new number phone: ");
                member.setPhone(phoneNumber);
                String email = IO.readln("Enter new email: ");
                member.setEmail(email);
                IO.println("Email:        " + member.getEmail());
                IO.println("Phone:        " + member.getPhone());
                IO.println("Info was updateded successfully");
                memberFound = true;
                break;
            }
        }

        if(!memberFound){
            IO.println("Member not found \nYou cannot update member's info");
        }

    }


    public void deleteMemberById(ArrayList<Member> members){

        int memberId = Integer.parseInt(IO.readln("Enter member ID: "));

        boolean foundMember = false;

        for(Member member : members){
            if(memberId == member.getId()){
                members.remove(member);
                IO.println("Member was deleted successfully");
                foundMember = true;
                break;
            }
        }

        if(!foundMember){
            IO.println("Member was not found\nYou can not delete member");
        }

    }

}