package DigitalLibrarySystem;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class BorrowedRecord {
    private final User user;
    private final Book book;
    private final LocalDateTime borrowDate;
    private final LocalDateTime dueDate;
    private LocalDateTime returnDate;

    public BorrowedRecord(User user, Book book){
        this.user = user;
        this.book = book;
        borrowDate = LocalDateTime.now();
        dueDate = LocalDateTime.now().plusDays(14);
    }
    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public boolean isOverdue(){
        if(returnDate == null) {
            return LocalDateTime.now().isAfter(dueDate);
        }
        return returnDate.isAfter(dueDate);
    }
    

    //tarih farkını bu şekilde bulabilirsin
    public String printDetails(){
        LocalDateTime end = ((returnDate != null) ? returnDate : LocalDateTime.now() );
        long totalDay = ChronoUnit.DAYS.between(dueDate, end);
        long totalHour = ChronoUnit.HOURS.between(dueDate.plusDays(totalDay), end);

        String returned = ((returnDate != null) ? returnDate.toString() : "Not returned");

        return "User =" + user.getName() + " " + user.getSurname() + "\n" + 
        "Book=" + book.getName() + "\n" + 
        "Borrow Date=" + getBorrowDate() + "\n" + 
        "Due Date="  + getDueDate() + "\n" + 
        "Return Date=" + returned + "\n" + 
        "Over Due=" + (isOverdue() ? (totalDay + " days " + totalHour + " hours") : "No");
    }
    
    @Override
    public String toString(){
        return "Borrow History:\n" + printDetails();
    }

    public void remove() {
        user.getBorrowedBooks().remove(getBook());
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public String getName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }

    public void setAvailable(boolean b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setAvailable'");
    }

    
}
