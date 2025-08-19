import java.util.Objects;

public class Book {
    private final String title;
    private final String author;
    private final int year;
    private final String isbn;
    private final String genre;

    public Book(String title, String author, int year, String isbn, String genre) {
        this.title = Objects.requireNonNullElse(title, "");
        this.author = Objects.requireNonNullElse(author, "");
        this.year = year;
        this.isbn = Objects.requireNonNullElse(isbn, "");
        this.genre = Objects.requireNonNullElse(genre, "");
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return String.format("%s by %s (%d) | ISBN: %s | %s", title, author, year, isbn, genre);
    }
}


