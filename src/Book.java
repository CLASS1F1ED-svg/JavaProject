public class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public void displayInfo() {
        System.out.println(title + " by " + author);
    }

    public static void main(String[] args) {
        Book book = new Book("The Hobbit", "J.R.R. Tolkien");
        book.displayInfo();
    }
}
