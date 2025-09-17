package com.lld.lms.entities;
import java.util.List;

public interface BookRepository {

	void addBook(Book book);
    void removeBook(String ISBN);
    Book getBookByISBN(String ISBN);
    List<Book> searchByTitle(String title);
    List<Book> searchByAuthor(String author);
}
