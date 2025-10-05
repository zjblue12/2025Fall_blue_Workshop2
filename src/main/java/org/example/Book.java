package org.example;

//Here is an outline of what should go in your book class
//There should NOT be any code that deals with menus
//There should NOT be any code that takes in user input
//All this class cares about is book data
//and what to do when the book is checked in or out, that's it
public class Book {
    //properties
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckedIn;

    public Book(int id, String isbn, String title) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedIn = true; // all books start checked in
    }

    //getters and setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCheckedIn() {
        return isCheckedIn;
    }

    public void setCheckedIn(boolean checkedIn) {
        isCheckedIn = checkedIn;
    }

    private String checkedOutBy;

    public void checkOut(String name){
        if (isCheckedIn){
            isCheckedIn = false;
            System.out.println("Checked out by " + name);
        }
        else{
            System.out.println("This has already been checked out by " + checkedOutBy);
        }
    }

    public void checkIn(String name){
        if (!isCheckedIn){
            isCheckedIn = true;
            System.out.println(title + " checked in by " + name);
        }
        else{
            System.out.println("This has already been checked in.");
        }
    }

    @Override
    public String toString() {
        return id + " - " + title + " (ISBN: " + isbn + ") - " +
                (isCheckedIn ? "Available" : "Checked Out by " + checkedOutBy);
    }
}
