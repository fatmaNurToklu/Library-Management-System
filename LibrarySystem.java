package DigitalLibrarySystem;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibrarySystem {
    private Library<Book> library;
    private Map<String, User> users;
    private int defaultLoanDays = 14;
    private double dailyFine = 1.0;
    private List<BorrowedRecord> borrowedRecord;

    public LibrarySystem(int libraryCapacity) {
        library = new Library<>(libraryCapacity);
        users = new HashMap<>();
        borrowedRecord = new ArrayList<>();
    }

    public Library<Book> getLibrary() {
        return library;
    }

    public void setLibrary(Library<Book> library) {
        this.library = library;
    }

    public Map<String, User> getUsers() {
        return users;
    }

    public void setUsers(Map<String, User> users) {
        this.users = users;
    }

    public int getDefaultLoanDays() {
        return defaultLoanDays;
    }

    public double getDailyFine() {
        return dailyFine;
    }

    public ArrayList<BorrowedRecord> getBorrowedRecord() {
        return (ArrayList<BorrowedRecord>) borrowedRecord;
    }

    public void setBorrowedRecord(ArrayList<BorrowedRecord> borrowedRecord) {
        this.borrowedRecord = borrowedRecord;
    }

    public void addUser(User user) throws DuplicateUserException {
        if (user == null) {
            throw new IllegalArgumentException("User can not be null");
        } else if (users.containsKey(user.getUserId())) {
            throw new DuplicateUserException("User already registered: " + user.getUserId());
        }
        users.put(user.getUserId(), user);
        System.out.println("User registered successfully");
    }

    public User removeUser(String id) throws UserNotFoundException {
        if (id == null) {
            throw new IllegalArgumentException("User can not be null");
        } else if (!users.containsKey(id)) {
            throw new UserNotFoundException("User not found");
        }
        User removed = users.remove(id);
        System.out.println("User removed successfully");
        return removed;
    }

    public void addBook(Book book) throws DuplicateBookException {
        if (book == null) {
            throw new IllegalArgumentException("Book can not be null");
        }
        if (library.getBooks().contains(book)) {
            throw new DuplicateBookException("Book alredy registered: " + book.getBookId());
        }
        library.getBooks().add(book);
        System.out.println("Book registered successfully");
    }

    public Book removeBook(String id) throws BookNotFoundException {
        if (id == null) {
            throw new IllegalArgumentException("Book can not be null");
        }
        Book b = null;
        for (Book book : library.getBooks()) {
            if (!book.getBookId().equals(id)) {
                throw new BookNotFoundException("Book not found");
            }
            library.getBooks().remove(book);
            System.out.println("Book removed successfully");
            b = book;
        }
        return b;
    }

    public User findUserById(String id) throws UserNotFoundException {
        if (id == null) {
            throw new IllegalArgumentException("Id can not be null");
        } else if (!users.containsKey(id)) {
            throw new UserNotFoundException("User not found");
        }
        User user = users.get(id);
        return user;
    }

    public Book findBookById(String id) throws BookNotFoundException {
        if (id == null) {
            throw new IllegalArgumentException("Id can not be null");
        }
        for (Book book : library.getBooks()) {
            if (book.getBookId().equals(id)) {
                return book;
            }
        }
        throw new BookNotFoundException("Book not found");
    }

    public BorrowedRecord borrowBook(String bookId, String userId)
            throws UserNotFoundException, BookNotFoundException, AlreadyBorrowedException {
        BorrowedRecord record = null;

        if (bookId == null || userId == null) {
            throw new IllegalArgumentException("BookID or UserID can not be null");
        }

        User user = findUserById(userId);
        Book book = findBookById(bookId);

        if (!book.isAvailable()) {
            throw new AlreadyBorrowedException("Book already borrowed: " + bookId);
        }

        record = new BorrowedRecord(user, book);
        borrowedRecord.add(record);
        book.setAvailable(false);
        user.addBorrowedBook(record);

        if (!users.values().contains(user)) {
            throw new UserNotFoundException("User not found");
        }
        if (!library.copy().contains(book)) {
            throw new BookNotFoundException("Book not found");
        }

        return record;
    }

    public void returnBook(String userId, String bookId)
        throws UserNotFoundException, BookNotFoundException, AlreadyBorrowedException { // AlreadyBorrowedException fırlatmasına gerek kalmayacak ama imzada kalabilir.
    
    if (userId == null || bookId == null) {
        throw new IllegalArgumentException("BookID or UserID can not be null");
    }
    
    BorrowedRecord rec = null;
    User user = findUserById(userId);
    Book book = findBookById(bookId);

    for (BorrowedRecord r : borrowedRecord) {
        if (r.getUser().equals(user) && r.getBook().equals(book) && r.getReturnDate() == null) {
            rec = r;
            break;
        }
    }

    if (rec == null) {
        System.out.println("Hata: Bu kullanıcıda böyle bir ödünç kaydı bulunamadı.");
        return; 
    }

    rec.setReturnDate(LocalDateTime.now());
    book.setAvailable(true);

    user.removeBorrowedBook(rec);

    getFee(rec); 
    
    System.out.println("Book returned successfully");
}
    public double getFee(BorrowedRecord record) {
        LocalDateTime end = ((record.getReturnDate() != null) ? record.getReturnDate() : LocalDateTime.now());
        long totalDay = ChronoUnit.DAYS.between(record.getDueDate(), end);
        double fee = 0;
        if (record.isOverdue()) {
            if (totalDay <= getDefaultLoanDays()) {
                fee = (double) (getDailyFine() * totalDay);
            } else {
                // en fazla 5 zam yapılsın
                for (double i = 0; i < 5; i += 0.5) {
                    int lateDays = (int) totalDay - getDefaultLoanDays();
                    fee += (getDailyFine() * totalDay) + (i * lateDays);
                }
            }
        }
        System.out.println("OverDue Fee: " + fee);
        return fee;
    }
}
