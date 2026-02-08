package digitallibrary.domain;

import java.util.ArrayList;
import java.util.List;
import digitallibrary.exceptions.BookNotFoundException;
import digitallibrary.exceptions.InvalidRequestException;
import digitallibrary.exceptions.BookNotAvailableException;


public class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) {
            throw new InvalidRequestException("Book cannot be null");
        }
        books.add(book);
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book findBookById(long id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        throw new BookNotFoundException("Book with id=" + id + " not found");
    }

    public void borrowBook(long bookId) {
        Book book = findBookById(bookId);

        if (!book.isAvailable()) {
            throw new BookNotAvailableException(
                    "Book with id=" + bookId + " is already borrowed"
            );
        }

        book.setAvailable(false);
    }
}