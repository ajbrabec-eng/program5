import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * The Library class. Stores and searches books.
 *
 * @author Alayna Brabec
 * @email ajbrabec@mtu.edu
 * @date 12/15/2026
 */
public class Library {

    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public Library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }
public void loadBooks(String filename) throws FileNotFoundException {
    Scanner scanner = new Scanner(new File(filename));

    int numberOfBooks = Integer.parseInt(scanner.nextLine().trim());

    for (int i = 0; i < numberOfBooks; i++) {
        int id = Integer.parseInt(scanner.nextLine().trim());
        String title = scanner.nextLine();
        String author = scanner.nextLine();
        String keywordLine = scanner.nextLine();

        List<String> keywords = new ArrayList<>();

        for (String keyword : keywordLine.split(",")) {
            keywords.add(keyword.trim());
        }

        Book book = new Book(title, author, id, keywords);
        books.add(book);
    }

    scanner.close();
}
public List<Book> getAllBooks() {
    return new ArrayList<>(books);
}

public void removeBook(Book book) {
    books.remove(book);
}

public Book getBookById(int id) {
    for (Book book : books) {
        if (book.getId() == id) {
            return book;
        }
    }

    return null;
}
public List<String> getAllKeywords() {
    List<String> keywords = new ArrayList<>();

    for (Book book : books) {
        for (String keyword : book.getKeywords()) {
            if (!keywords.contains(keyword)) {
                keywords.add(keyword);
            }
        }
    }

    return keywords;
}
public List<Book> getAllBooksByAuthor(String author) {
    List<Book> results = new ArrayList<>();

    for (Book book : books) {
        if (book.getAuthor().equalsIgnoreCase(author)) {
            results.add(book);
        }
    }

    return results;
}
public List<Book> getAllBooksWithKeyword(String keyword) {
    List<Book> results = new ArrayList<>();

    for (Book book : books) {
        for (String bookKeyword : book.getKeywords()) {
            if (bookKeyword.equalsIgnoreCase(keyword)) {
                results.add(book);
                break;
            }
        }
    }

    return results;
}
public List<Book> getAllBooksWithTitleLike(String search) {
    List<Book> results = new ArrayList<>();

    for (Book book : books) {
        if (book.getTitle().toLowerCase().contains(search.toLowerCase())) {
            results.add(book);
        }
    }

    return results;
}
}