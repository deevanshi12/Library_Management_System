package model;

public class User {
    private int userID;
    private String userName;
    private String contact;

    public User (int ID, String Name, String cont) {
        this.userID = ID;
        this.userName = Name;
        this.contact = cont;
    }

    public User() {

    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact (String contact) {
        this.contact = contact;
    }

    public void displayUser() {
        System.out.println("User ID: " + getUserID());
        System.out.println("Name: " + getUserName());
        System.out.println("Contact: " + getContact());
    }

}
