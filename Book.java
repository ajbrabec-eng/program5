import java.util.List;
import java.util.ArrayList;

public class Book {

    private String title;
    private String author;
    private int id;
    private List<String> keywords;

    public Book() {
    this.title = "";
    this.author = "";
    this.id = 0;
    this.keywords = new ArrayList<>();
}

public Book(String title, String author, int id, List<String> keywords) {
    this.title = title;
    this.author = author;
    this.id = id;
    this.keywords = new ArrayList<>(keywords);
}
public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getAuthor() {
    return author;
}

public void setAuthor(String author) {
    this.author = author;
}

public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}
public List<String> getKeywords() {
    return new ArrayList<>(keywords);
}

public void setKeywords(List<String> keywords) {
    this.keywords = new ArrayList<>(keywords);
}
}