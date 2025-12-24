package librarymanagement.repository;

import java.util.*;
import librarymanagement.model.Book;
import librarymanagement.model.IssuedBook;


public class LibraryRepository {

    public HashMap<Integer, Book> books = new HashMap<>();
    public ArrayList<IssuedBook> issuedBooks = new ArrayList<>();
}