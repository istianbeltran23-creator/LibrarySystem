public class Books {
    private String isbn;
    private String title;
    private String author;
    private String status;

    public Books(String isbn, String title, String author, String status) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.status = status;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getStatus() { return status; }
    
    public void setStatus(String status) {
    this.status = status;
}
}