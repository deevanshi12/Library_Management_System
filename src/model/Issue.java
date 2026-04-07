package model;

import java.time.LocalDate;

public class Issue {
    private String issueID;
    private int bookID;
    private int userID;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Issue(String issueID, int bookID, int userID, LocalDate issueDate, LocalDate returnDate) {
        this.issueID = issueID;
        this.bookID = bookID;
        this.userID = userID;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public Issue() {

    }

    public String getIssueID() {
        return issueID;
    }

    public void setIssueID(String issueID) {
        this.issueID = issueID;
    }

    public int getBookID() {
        return bookID;
    }

    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
            this.returnDate = returnDate;
    }

    public void displayIssue() {
        System.out.println("Issue ID: " + getIssueID());
        System.out.println("Book ID: " + getBookID());
        System.out.println("User ID: " + getIssueID());
        System.out.println("Isuue Date: " + getIssueDate());
        System.out.println("Return Date: " + getReturnDate());
    }
}
