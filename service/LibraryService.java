package librarymanagement.service;

import java.util.ArrayList;
import java.util.Collections;

import librarymanagement.model.Book;
import librarymanagement.model.IssuedBook;
import librarymanagement.repository.LibraryRepository;


public class LibraryService {

    LibraryRepository repo = new LibraryRepository();

    public void addBook(Book book) {
        repo.books.put(book.getId(), book);
    }

    public Book searchBook(int id) {
        return repo.books.get(id); // O(1)
    }

    public void issueBook(int id, String user) {
        Book book = repo.books.get(id);
        if (book != null && !book.isIssued()) {
            book.setIssued(true);
            repo.issuedBooks.add(new IssuedBook(id, user));
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book not available");
        }
    }

    public void returnBook(int id) {
        Book book = repo.books.get(id);
        if (book != null && book.isIssued()) {
            book.setIssued(false);
            System.out.println("Book returned successfully");
        }
    }

    //searching book in libarary
    public Book binarySearchBook(int id) {

    ArrayList<Integer> ids = new ArrayList<>(repo.books.keySet());
    Collections.sort(ids);

    int left = 0, right = ids.size() - 1;

    while (left <= right) {
        int mid = (left + right) / 2;

        if (ids.get(mid) == id)
            return repo.books.get(id);
        else if (ids.get(mid) < id)
            left = mid + 1;
        else
            right = mid - 1;
    }
    return null;
}

}
