class IssuedBook extends Book {
    private int issueDays;

    public IssuedBook(int id, String title, String author, boolean isIssued, int issueDays) {
        super(id, title, author, isIssued);
        this.issueDays = issueDays;
    }

    public int getIssueDays() {
        return issueDays;
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author + " | Issued for: " + issueDays + " days");
    }
}