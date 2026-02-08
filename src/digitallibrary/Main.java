package digitallibrary;

import digitallibrary.domain.Book;
import digitallibrary.domain.LibraryUser;
import digitallibrary.domain.StudentUser;
import digitallibrary.domain.AdminUser;

import digitallibrary.repository.BookRepository;
import digitallibrary.repository.UserRepository;
import digitallibrary.repository.InMemoryBookRepository;
import digitallibrary.repository.InMemoryUserRepository;

import digitallibrary.service.LibraryService;
import digitallibrary.service.UserService;

public class Main {
    public static void main(String[] args) {

        // ===== Repositories (IN MEMORY, NO DATABASE) =====
        BookRepository bookRepository = new InMemoryBookRepository();
        UserRepository userRepository = new InMemoryUserRepository();

        // ===== Services =====
        LibraryService libraryService = new LibraryService(bookRepository);
        UserService userService = new UserService(userRepository);

        // ===== Create books =====
        Book book1 = new Book(1, "Clean Code", "Robert C. Martin", true);
        Book book2 = new Book(2, "Effective Java", "Joshua Bloch", true);

        libraryService.addBook(book1);
        libraryService.addBook(book2);

        // ===== Create users (polymorphism) =====
        LibraryUser student = new StudentUser(1, "Student", "student@mail.com");
        LibraryUser admin = new AdminUser(2, "Admin", "admin@mail.com");

        userService.registerUser(student);
        userService.registerUser(admin);

        // ===== Show users =====
        System.out.println("Users:");
        for (LibraryUser u : userService.getAllUsers()) {
            System.out.println("- " + u.getId() + " " + u.getName() + " role=" + u.getRole());
        }

        // ===== Show books =====
        System.out.println("\nBooks:");
        for (Book b : libraryService.getAllBooks()) {
            System.out.println("- " + b.getId() + " " + b.getTitle() + " available=" + b.isAvailable());
        }

        // ===== Stream / Lambda =====
        System.out.println("\nAvailable books:");
        libraryService.getAvailableBooks()
                .forEach(b -> System.out.println("- " + b.getTitle()));

        System.out.println("\nBooks sorted by title:");
        libraryService.getBooksSortedByTitle()
                .forEach(b -> System.out.println("- " + b.getTitle()));

        // ===== Exceptions demo =====
        try {
            libraryService.borrowBook(1);
            libraryService.borrowBook(1); // exception
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        try {
            libraryService.borrowBook(999); // not found
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        try {
            libraryService.returnBook(1);
            System.out.println("Book 1 returned");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
