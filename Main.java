package DigitalLibrarySystem;

import java.util.Map;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   KÜTÜPHANE YÖNETİM SİSTEMİ TESTİ");
        System.out.println("=========================================\n");

        // 1. SİSTEM KURULUMU (Kapasite: 5 Kitap)
        LibrarySystem system = new LibrarySystem(5);

        // 2. KULLANICI VE KİTAP OLUŞTURMA
        User u1 = new User("Ahmet", "Yılmaz", "U101", "ahmet@student.edu");
        Admin a1 = new Admin("Zeynep", "Hoca", "A001", "zeynep@admin.com");

        Book b1 = new Book("Sefiller", "Victor Hugo", "B001", 1200, Genre.Classic);
        Book b2 = new Book("Yapay Zeka", "Arif Mandacı", "B002", 350, Genre.Scientific);
        Book b3 = new Book("Harry Potter", "J.K. Rowling", "B003", 400, Genre.Fiction);
        
        // Kapasite testi için ekstra kitap
        Book b4 = new Book("Nutuk", "M.K. Atatürk", "B004", 600, Genre.Classic); 

        // 3. SİSTEME KAYIT (Registration)
        System.out.println("--- Kayıt İşlemleri ---");
        try {
            // Kullanıcıları ekle
            system.addUser(u1);
            system.addUser(a1);

            // Kitapları ekle (LibrarySystem üzerinden ekliyoruz ki kontroller çalışsın)
            system.addBook(b1);
            system.addBook(b2);
            system.addBook(b3);
            system.addBook(b4);
            
            // Duplicate (Aynı Kitap) Hatası Testi
            // system.addBook(b1); // Bunu açarsan hata fırlatır.

        } catch (DuplicateUserException | DuplicateBookException e) {
            System.err.println("Kayıt Hatası: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Beklenmedik Hata: " + e.getMessage());
        }

        System.out.println("\n--- Kütüphanedeki Kitaplar (Alfabetik) ---");
        system.getLibrary().listBooksAlphabetically();


        // 4. ÖDÜNÇ ALMA SENARYOSU (Happy Path)
        System.out.println("\n>>> SENARYO 1: Ahmet 'Sefiller' kitabını ödünç alıyor...");
        try {
            BorrowedRecord record = system.borrowBook("B001", "U101");
            System.out.println("BAŞARILI: Kitap verildi.");
            System.out.println(record.toString());
            
        } catch (UserNotFoundException | BookNotFoundException | AlreadyBorrowedException e) {
            System.err.println("İŞLEM BAŞARISIZ: " + e.getMessage());
        }


        // 5. HATA SENARYOSU (AlreadyBorrowedException)
        System.out.println("\n>>> SENARYO 2: Zeynep Hoca da 'Sefiller' kitabını istiyor...");
        try {
            system.borrowBook("B001", "A001");
            
        } catch (AlreadyBorrowedException e) {
            System.out.println("BEKLENEN HATA YAKALANDI: " + e.getMessage());
            // Çıktı: Book already borrowed: B001
        } catch (Exception e) {
            System.err.println("Diğer hata: " + e.getMessage());
        }


        // 6. İADE ETME SENARYOSU (Return Book)
        System.out.println("\n>>> SENARYO 3: Ahmet kitabı iade ediyor...");
        try {
            // Not: User.java'da removeBorrowedBook güncellemesini yaptıysan burası hatasız çalışır.
            system.returnBook("U101", "B001");
            // Fee hesaplaması LibrarySystem içinde print ediliyor.
            
        } catch (Exception e) {
            System.err.println("İade Hatası: " + e.getMessage());
            e.printStackTrace();
        }


        // 7. KATEGORİ RAPORU (Map Kullanımı)
        System.out.println("\n--- Kütüphane Kategori Analizi ---");
        Map<Genre, List<Book>> bolumler = system.getLibrary().bookSections();
        
        for (Map.Entry<Genre, List<Book>> entry : bolumler.entrySet()) {
            System.out.println("Kategori: " + entry.getKey() + " | Adet: " + entry.getValue().size());
            for(Book b : entry.getValue()) {
                System.out.println("  - " + b.getName());
            }
        }
    }
}