package digitallibrary.controller;

import digitallibrary.service.LibraryService;

public class BookController {

    private final LibraryService libraryService;

    public BookController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    // GET /books
    public void getAllBooks() {
        System.out.println("GET /books");
        libraryService.getAllBooks();
    }

    // POST /books/{id}/borrow
    public void borrowBook(long id) {
        System.out.println("POST /books/" + id + "/borrow");
        libraryService.borrowBook(id);
    }

    // POST /books/{id}/return
    public void returnBook(long id) {
        System.out.println("POST /books/" + id + "/return");
        libraryService.returnBook(id);
    }
}
