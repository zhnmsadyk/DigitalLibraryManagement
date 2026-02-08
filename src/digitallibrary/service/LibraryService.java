package digitallibrary.service;

import digitallibrary.domain.Book;
import digitallibrary.exceptions.BookNotAvailableException;
import digitallibrary.exceptions.BookNotFoundException;
import digitallibrary.exceptions.InvalidRequestException;
import digitallibrary.repository.BookRepository;

import java.util.List;

public class LibraryService {

    private final BookRepository bookRepository;

    public LibraryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new InvalidRequestException("Book cannot be null");
        }
        bookRepository.add(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book findBookById(long id) {
        Book book = bookRepository.findById(Long.valueOf(id));
        if (book == null) {
            throw new BookNotFoundException("Book with id=" + id + " not found");
        }
        return book;
    }

    public void borrowBook(long bookId) {
        Book book = findBookById(bookId);

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book with id=" + bookId + " is already borrowed");
        }

        book.setAvailable(false);
        bookRepository.update(book);
    }

    public void returnBook(long bookId) {
        Book book = findBookById(bookId);

        if (book.isAvailable()) {
            throw new InvalidRequestException("Book with id=" + bookId + " is not borrowed");
        }

        book.setAvailable(true);
        bookRepository.update(book);
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findAll()
                .stream()
                .filter(Book::isAvailable)
                .toList();
    }

    public List<Book> getBooksSortedByTitle() {
        return bookRepository.findAll()
                .stream()
                .sorted(java.util.Comparator.comparing(Book::getTitle))
                .toList();
    }

}