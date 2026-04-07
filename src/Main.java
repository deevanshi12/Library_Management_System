import model.Book;
import model.User;
import model.Issue;
import db.DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

       /* Book b1 = new Book(102, "Shatter Me", "Tahereh Mafi", 3);
        Book b2 = new Book();
        b2.setBookName("Powerless");
        b2.setAuthorName("Lauren Roberts");
        b2.setBookID(101);
        b2.setQuantity(2);

        b1.displayBook();
        b2.displayBook();

        User u1 = new User(1001, "Rakshita", "9836291782");
        User u2 = new User();

        u2.setUserID(1002);
        u2.setUserName("Yashika");
        u2.setContact("8739563814");

        u1.displayUser();
        u2.displayUser();

        Issue i1 = new Issue("A101", 101, 1001, LocalDate.of(2026,3,25), LocalDate.of(2026,4,5));
        Issue i2 = new Issue();

        i2.setIssueID("A102");
        i2.setBookID(102);
        i2.setUserID(1002);
        i2.setIssueDate(LocalDate.of(2026,4,10));
        i2.setReturnDate(LocalDate.of(2026,4,25));

        i1.displayIssue();
        i2.displayIssue();*/

        DBConnection con = new DBConnection();


    }
}

