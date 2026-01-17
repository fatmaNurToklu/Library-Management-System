package DigitalLibrarySystem;

public class Book {
    private String name;
    private String author;
    private String bookId;
    private int pageNumber;
    private Genre genre;
    private boolean isAvailable;

    public Book(String name, String author, String bookId, int pageNumber, Genre genre){
        this.name = name;
        this.author = author;
        this.bookId = bookId;
        this.pageNumber = pageNumber;
        this.genre = genre;
        isAvailable = true;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    //hashCode yazımı
    @Override
    public int hashCode(){
        return bookId.hashCode();
    }

    //equals yazımı
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Book)) return false;
        Book book = (Book) o;
        return bookId.equals(book.bookId);
    }

    
    public String printDetails(){
        return ("Name=" + getName() + ", Author=" + getAuthor() +
         ", Book ID=" + getBookId() + ", Page Number=" + getPageNumber() + ", Book Genre=" + getGenre() + ", Available=" + isAvailable());
    }

    @Override
    public String toString(){
        return "[Book:" + printDetails() + "]";
    }
}
