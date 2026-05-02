/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */
import java.util.ArrayList;

public class User {

    private String fullName;
    private String username;
    private String email;
    private String password;
    private String role;
    private String status;

    private ArrayList<String> borrowedBooks;
    private ArrayList<String> favoriteBooks;

   
    public User(String fullName, String username, String email, String password, String role) {
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.status = "Active";

        this.borrowedBooks = new ArrayList<>();
        this.favoriteBooks = new ArrayList<>();
    }

    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getStatus() { return status; }
    public ArrayList<String> getBorrowedBooks() { return borrowedBooks; }
    public ArrayList<String> getFavoriteBooks() { return favoriteBooks; }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }


    public void borrowBook(String isbn) {
        if (!borrowedBooks.contains(isbn)) {
            borrowedBooks.add(isbn);
        }
    }

 
    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    public void addFavorite(String isbn) {
        if (!favoriteBooks.contains(isbn)) {
            favoriteBooks.add(isbn);
        }
    }

    public void removeFavorite(String isbn) {
        favoriteBooks.remove(isbn);
    }


    public boolean checkPassword(String inputPass) {
        return this.password.equals(inputPass);
    }


    public boolean isAdmin() {
        return role.equalsIgnoreCase("admin");
    }

 
    public boolean isActive() {
        return status.equalsIgnoreCase("Active");
    }
}
