import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BookDatabase {
    private final List<Book> books = new ArrayList<>();

    public void load(String csvPath) throws Exception {
        books.clear();
        books.addAll(BookReader.readFromCsv(csvPath));
    }

    public void add(Book book) {
        books.add(Objects.requireNonNull(book));
    }

    public List<Book> listAll() {
        return new ArrayList<>(books);
    }

    public List<Book> searchByTitle(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> sortByYear(boolean ascending) {
        return books.stream()
                .sorted(ascending ? Comparator.comparingInt(Book::getYear)
                        : Comparator.comparingInt(Book::getYear).reversed())
                .collect(Collectors.toList());
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        BookDatabase db = new BookDatabase();
        String defaultCsv = "books.csv";
        try {
            db.load(defaultCsv);
            System.out.println("Loaded books from " + defaultCsv + ": " + db.listAll().size());
        } catch (Exception e) {
            System.out.println("Could not load '" + defaultCsv + "' (" + e.getMessage() + "). You can add books manually.");
        }

        while (true) {
            System.out.println("\nBook Database");
            System.out.println("1) List all");
            System.out.println("2) Search by title");
            System.out.println("3) Search by author");
            System.out.println("4) Sort by year asc");
            System.out.println("5) Sort by year desc");
            System.out.println("6) Add a book");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    db.listAll().forEach(System.out::println);
                    break;
                case "2":
                    System.out.print("Title contains: ");
                    db.searchByTitle(scanner.nextLine()).forEach(System.out::println);
                    break;
                case "3":
                    System.out.print("Author contains: ");
                    db.searchByAuthor(scanner.nextLine()).forEach(System.out::println);
                    break;
                case "4":
                    db.sortByYear(true).forEach(System.out::println);
                    break;
                case "5":
                    db.sortByYear(false).forEach(System.out::println);
                    break;
                case "6":
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Year: ");
                    int year = 0;
                    try { year = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception ignored) {}
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Genre: ");
                    String genre = scanner.nextLine();
                    db.add(new Book(title, author, year, isbn, genre));
                    System.out.println("Added.");
                    break;
                case "0":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}


