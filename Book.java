// Create a book class, then a few instances, and then
// reassign the instances to each other to show how pointers work

public class Book {
    private String title;
    private String author;
    private String publisher;
    int num_pages;

    public Book(String ti, String au, String pu, int pg) {
        this.title = ti;
        this.author = au;
        this.publisher = pu;
        this.num_pages = pg;
    }


    // Title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // Publisher
    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    // Pages, number of
    public int getNum_pages() {
        return num_pages;
    }

    public void setNum_pages(int num_pages) {
        this.num_pages = num_pages;
    }

    // Describe the book
    public void describe() {
        System.out.println("*** Book Details ***" + "\n" +
                "Title: " + title + "\n" +
                "Author: " + author + "\n" +
                "Publisher: " + publisher + "\n" +
                "Pages: " + num_pages + "\n");
    }
}
