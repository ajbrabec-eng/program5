public class LibraryTest {
    public static void main(String[] args) throws Exception {

        Library library = new Library();

        library.loadBooks("librarybooks.txt");

        System.out.println("Books loaded: "
            + library.getAllBooks().size());

        System.out.println("Keywords found: "
            + library.getAllKeywords().size());

        System.out.println("Books by Douglas Adams: "
            + library.getAllBooksByAuthor("Douglas Adams").size());

        System.out.println("Books with Science Fiction keyword: "
            + library.getAllBooksWithKeyword("Science Fiction").size());

        System.out.println("Books with Harry in title: "
            + library.getAllBooksWithTitleLike("Harry").size());

        Book book = library.getBookById(1);

        if (book != null) {
            System.out.println("Book with ID 1: " + book.getTitle());

            library.removeBook(book);
        }

        System.out.println("Books after removing ID 1: "
            + library.getAllBooks().size());
    }
}