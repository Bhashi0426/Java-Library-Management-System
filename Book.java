class Book {
    protected int id;
    protected String title;
    protected String author;
    protected boolean isIssued;

    public Book(int id, String title, String author, boolean isIssued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = isIssued;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean getIsIssued() {
        return isIssued;
    }

    public void setIssued(boolean issued) {
        this.isIssued = issued;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author + " | Issued: " + isIssued);
    }
}