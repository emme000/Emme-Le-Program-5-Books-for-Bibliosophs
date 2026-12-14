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
        if (keywords != null) {
            this.keywords = new ArrayList<>(keywords);
        } else {
            this.keywords = new ArrayList<>();
        }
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
        if (keywords != null) {
            this.keywords = new ArrayList<>(keywords);
        } else {
            this.keywords = new ArrayList<>();
        }
    }

    @Override
    public String toString() {
        return "[" + id + "] \"" + title + "\" by " + author + " " + keywords;
    }
}