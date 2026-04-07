package model;

public class Book {
    private int bookID;
    private String bookName;
    private String authorName;
    private int quantity;

    public Book(int ID, String Name, String author, int qty) {
        this.bookID = ID;
        this.bookName = Name;
        this.authorName = author;
        this.quantity = qty;
    }

    public Book() {

    }

    public int getBookID() {
        return bookID;
    }

    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 1) {
            this.quantity = quantity;
        }
        else {
            System.out.println("Invalid!");
        }
    }

    public void displayBook() {
        System.out.println("Book ID: " + getBookID());
        System.out.println("Title: " + getBookName());
        System.out.println("Author Name: " + getAuthorName());
        System.out.println("Quantity: " + getQuantity());
    }

}
