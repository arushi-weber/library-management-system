package librarymanagement.controller;

import librarymanagement.model.Book;
import librarymanagement.service.LibraryService;


public class LibraryController {

    LibraryService service = new LibraryService();

    public void addBook(int id, String title, String author) {
        service.addBook(new Book(id, title, author));
    }

    public void issueBook(int id, String user) {
        service.issueBook(id, user);
    }

    //HashMap search – O(1)
    public void searchBook(int id) {
        Book book = service.searchBook(id);
        System.out.println(book != null ? book : "Book not found");
    }

    //Binary Search – O(log n)
    public void searchBookBinary(int id) {
    Book book = service.binarySearchBook(id);
    System.out.println(book != null ? book : "Book not found");
}

}
