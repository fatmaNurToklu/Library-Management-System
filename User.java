package DigitalLibrarySystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//<User> kullanmak daha güvenli burada.
public class User implements Comparable<User>{
    private String name;
    private String surname;
    private String userId;
    private String email;
    private List<BorrowedRecord> borrowedBooks;
    private boolean isAdmin;

    public User(String name, String surname, String userId, String email) {
        this.name = name;
        this.surname = surname;
        this.userId = userId;
        this.email = email;
        borrowedBooks = new ArrayList<>();
        isAdmin = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid e-mail: " + email);
        }
        this.email = email;
    }

    //dışarıdan bir listeyi değiştirmesin diye
    public List<BorrowedRecord> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    public void removeBorrowedBook(BorrowedRecord record) {
    if (borrowedBooks.contains(record)) {
        borrowedBooks.remove(record);
    }
}
    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean isAdmin) {
        this.isAdmin = isAdmin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof User))
            return false;
        User user = (User) o;
        return userId.equals(user.getUserId());
    }

    @Override
    public int hashCode() {
        return userId.hashCode();
    }

    @Override
    public int compareTo(User user){
        if(user == null) throw new IllegalArgumentException();
        return this.getUserId().compareToIgnoreCase(user.getUserId());
    }

    public void addBorrowedBook(BorrowedRecord book) throws AlreadyBorrowedException{
        if(borrowedBooks.contains(book)){
            throw new AlreadyBorrowedException("Book is alreard borrowed.");
        }else{
            borrowedBooks.add(book);
            System.out.println("Book is borrowed by user successfully.");
        }
    }

    public String printDetails() {
        return "Name=" + getName() + ", Surname=" + getSurname() + ", User ID=" + getUserId() +
                ", User Email=" + getEmail();
    }

    @Override
    public String toString() {
        return "[User:" + printDetails() + "]";
    }
}
