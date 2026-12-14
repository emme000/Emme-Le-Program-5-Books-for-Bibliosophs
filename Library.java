/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Emme Le
 * @email etle@mtu.edu
 * 
 * 
 *
 * @date 12/11/2026
 */

public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public Library(List<Book> books) {
        if (books != null) {
            this.books = new ArrayList<>(books);
        } else {
            this.books = new ArrayList<>();
        }
    }

    public void loadBooks(String filename) {
        File file = new File(filename);
        try (Scanner scanner = new Scanner(file)) {
            if (!scanner.hasNextInt()) {
                return;
            }

            int quantity = scanner.nextInt();
            scanner.nextLine();

            for (int i = 0; i < quantity && scanner.hasNextInt(); i++) {
                int id = scanner.nextInt();
                scanner.nextLine();

                String title = scanner.nextLine();
                String author = scanner.nextLine();
                String keywordsLine = scanner.nextLine();

                List<String> keywordsList = new ArrayList<>();
                if (!keywordsLine.isEmpty()) {
                    String[] splitKeywords = keywordsLine.split(",");
                    for (String kw : splitKeywords) {
                        keywordsList.add(kw);
                    }
                }

                books.add(new Book(title, author, id, keywordsList));
            }
        } 
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public void removeBook(Book book) {
        if (book == null) {
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == book.getId()) {
                books.remove(i);
                break;
            }
        }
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
        Set<String> uniqueKeywords = new HashSet<>();
        for (Book book : books) {
            uniqueKeywords.addAll(book.getKeywords());
        }
        return List.copyOf(uniqueKeywords);
    }

    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        if (author == null) {
            return results;
        }

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> results = new ArrayList<>();
        if (keyword == null) {
            return results;
        }

        for (Book book : books) {
            for (String kw : book.getKeywords()) {
                if (kw.equalsIgnoreCase(keyword)) {
                    results.add(book);
                    break;
                }
            }
        }
        return results;
    }

    public List<Book> getAllBooksWithTitleLike(String searchString) {
        List<Book> results = new ArrayList<>();
        if (searchString == null) {
            return results;
        }

        String targetLower = searchString.toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(targetLower)) {
                results.add(book);
            }
        }
        return results;
    }
}

