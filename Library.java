package DigitalLibrarySystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library<T extends Book> {
    private ArrayList<T> books;
    private int size;

    public Library(int size) {
        books = new ArrayList<>();
        this.size = size;
    }

    public ArrayList<T> getBooks() {
        return books;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Map<Genre, List<T>> bookSections() {
        HashMap<Genre, List<T>> sections = new HashMap<>();

        for (T book : books) {
            Genre genre = book.getGenre();

            if (!sections.containsKey(genre)) {
                sections.put(genre, new ArrayList<>());
            }
            sections.get(genre).add(book);
        }
        return sections;
    }

    public ArrayList<T> copy() {
        ArrayList<T> myBooks = new ArrayList<>();

        for (int i = 0; i < books.size(); i++) {
            myBooks.add(books.get(i));
        }
        return myBooks;
    }

    public void listBooks() {
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ") " + books.get(i).toString());
        }
    }

    public void addBook(T book) throws DuplicateBookException {
        // 1. Kapasite Kontrolü
        if (books.size() >= size) {
            System.out.println("Hata: Kütüphane kapasitesi (" + size + ") dolu! Kitap eklenemedi.");
            return;
        }

        // 2. Aynı Kitap Kontrolü (Book sınıfındaki equals metodunu kullanır)
        if (books.contains(book)) {
            throw new DuplicateBookException("Bu kitap (" + book.getName() + ") kütüphanede zaten var!");
        }

        // 3. Ekleme
        books.add(book);
    }

    public void listBooksAlphabetically() {
        ArrayList<T> sortedBooks = copy();

        Collections.sort(sortedBooks, (book1, book2) -> book1.getName().compareToIgnoreCase(book2.getName()));
        for (int i = 0; i < sortedBooks.size(); i++) {
            System.out.println((i + 1) + ") " + sortedBooks.get(i).toString());
        }
    }
}
