package librarymanagement.model;


public class IssuedBook {

    private int bookId;
    private String issuedTo;

    public IssuedBook(int bookId, String issuedTo) {
        this.bookId = bookId;
        this.issuedTo = issuedTo;
    }

    public int getBookId() {
        return bookId;
    }

    public String getIssuedTo() {
        return issuedTo;
    }
}
