package digitallibrary.domain;

public class BookBuilder {
    private long id;
    private String title;
    private String author;
    private boolean available = true;

    public BookBuilder id(long id) {
        this.id = id;
        return this;
    }

    public BookBuilder title(String title) {
        this.title = title;
        return this;
    }

    public BookBuilder author(String author) {
        this.author = author;
        return this;
    }

    public BookBuilder available(boolean available) {
        this.available = available;
        return this;
    }

    public Book build() {
        return new Book(id, title, author, available);
    }
}
