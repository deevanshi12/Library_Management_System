import db.DBConnection;
import model.Book;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.*;
import java.sql.Connection;
import java.time.LocalDate;

public class LibraryUI {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Library Management");
        frame.setSize(700, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // BoxLayout (vertical)
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        // Components
        JLabel label = new JLabel("Enter Book Title:");
        JTextField textField = new JTextField();
        JButton button = new JButton("Issue Book");

        // Center alignment
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        textField.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Size control
        textField.setMaximumSize(new Dimension(300, 400));
        button.setMaximumSize(new Dimension(250, 150));

        // Font (optional but looks better 😏)
        label.setFont(new Font("Arial", Font.BOLD, 30));
        textField.setFont(new Font("Arial", Font.ITALIC, 20));
        button.setFont(new Font("Arial", Font.BOLD, 18));

        // Add spacing + components
        frame.add(Box.createVerticalStrut(30));
        frame.add(label);

        frame.add(Box.createVerticalStrut(20));
        frame.add(textField);

        frame.add(Box.createVerticalStrut(25));
        frame.add(button);

        frame.add(Box.createVerticalGlue());

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String Book_Name = textField.getText();

                    if (Book_Name.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Enter Book Name!");
                        return;
                    }

                    Connection con = DBConnection.getConnection();

                    //1. Check Book
                    PreparedStatement pst1 = con.prepareStatement(
                            "SELECT * FROM Books WHERE Book_Name = ?"
                    );
                    pst1.setString(1, Book_Name);
                    ResultSet rs = pst1.executeQuery();

                    if (!rs.next()) {
                        JOptionPane.showMessageDialog(null, "Book not available!");
                        return;
                    }

                    int Book_ID = rs.getInt("Book_ID");
                    int qty = rs.getInt("Quantity");

                    // 2. Out of Stock
                    if (qty <= 0) {

                        PreparedStatement pstDate = con.prepareStatement(
                                "SELECT MIN(Due_Date) AS next_date FROM Issue WHERE Book_ID = ? AND Return_Date IS NULL"
                        );
                        pstDate.setInt(1, Book_ID);
                        ResultSet rsDate = pstDate.executeQuery();

                        if (rsDate.next() && rsDate.getDate("next_date") != null) {
                            JOptionPane.showMessageDialog(null,
                                    "Out of Stock!\nAvailable after: " + rsDate.getDate("next_date"));
                        } else {
                            JOptionPane.showMessageDialog(null, "Out of Stock!");
                        }
                        return;
                    }

                    //3. User ID input
                    String userInput = JOptionPane.showInputDialog("Enter User ID:");
                    if (userInput == null || userInput.isEmpty()) return;

                    int User_ID = Integer.parseInt(userInput);

                    //4. Check user exists
                    PreparedStatement pstUser = con.prepareStatement(
                            "SELECT * FROM Users WHERE User_ID = ?"
                    );
                    pstUser.setInt(1, User_ID);
                    ResultSet rsUser = pstUser.executeQuery();

                    if (!rsUser.next()) {

                        String User_Name = JOptionPane.showInputDialog("Enter User Name:");
                        String Contact = JOptionPane.showInputDialog("Enter Contact:");

                        PreparedStatement pstInsertUser = con.prepareStatement(
                                "INSERT INTO Users (User_ID, User_Name, Contact) VALUES (?, ?, ?)"
                        );

                        pstInsertUser.setInt(1, User_ID);
                        pstInsertUser.setString(2, User_Name);
                        pstInsertUser.setString(3, Contact);
                        pstInsertUser.executeUpdate();
                    }

                    //5. Prevent duplicate issue
                    PreparedStatement pstCheck = con.prepareStatement(
                            "SELECT * FROM Issue WHERE Book_ID = ? AND User_ID = ? AND Return_Date IS NULL"
                    );
                    pstCheck.setInt(1, Book_ID);
                    pstCheck.setInt(2, User_ID);
                    ResultSet rsCheck = pstCheck.executeQuery();

                    if (rsCheck.next()) {
                        JOptionPane.showMessageDialog(null, "You already have this book issued!");
                        return;
                    }

                    //6. Safe quantity update
                    PreparedStatement pst3 = con.prepareStatement(
                            "UPDATE Books SET Quantity = Quantity - 1 WHERE Book_ID = ? AND Quantity > 0"
                    );
                    pst3.setInt(1, Book_ID);

                    int rows = pst3.executeUpdate();

                    if (rows == 0) {
                        JOptionPane.showMessageDialog(null, "Out of Stock! Try later.");
                        return;
                    } else {
                        System.out.println("Update success");
                    }

                    //7. Insert issue
                    PreparedStatement pst2 = con.prepareStatement(
                            "INSERT INTO Issue (Book_ID, User_ID, Isuue_Date, Due_Date, Return_Date) VALUES (?, ?, ?, ?, ?)"
                    );

                    pst2.setInt(1, Book_ID);
                    pst2.setInt(2, User_ID);
                    pst2.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
                    pst2.setDate(4, java.sql.Date.valueOf(LocalDate.now().plusDays(7)));
                    pst2.setNull(5, java.sql.Types.DATE);

                    int insertRows = pst2.executeUpdate();

                    if (insertRows > 0) {
                        JOptionPane.showMessageDialog(null, "Book Issued Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Issue Failed!");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        frame.setVisible(true);
    }
}