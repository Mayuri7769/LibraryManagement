package com.lld.lms.entities;
import java.util.*;
import java.util.logging.Logger;

public class Branch implements BookRepository {

	private static final Logger logger = Logger.getLogger(Branch.class.getName());

    private String name;
    private Map<String, Book> books;
    private Set<String> borrowedBooks;
    private Map<String, Queue<Patron>> reservationQueue;
    private NotificationService notificationService;

    public Branch(String name, NotificationService notificationService) {
        this.name = name;
        this.books = new HashMap<>();
        this.borrowedBooks = new HashSet<>();
        this.reservationQueue = new HashMap<>();
        this.notificationService = notificationService;
    }

    public String getName() { return name; }

    @Override
    public void addBook(Book book) {
        books.put(book.getISBN(), book);
        logger.info("Added book: " + book);
    }

    @Override
    public void removeBook(String ISBN) {
        if (books.containsKey(ISBN)) {
            books.remove(ISBN);
            logger.info("Removed book with ISBN: " + ISBN);
        }
    }

    @Override
    public Book getBookByISBN(String ISBN) {
        return books.get(ISBN);
    }

    @Override
    public List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    public boolean checkoutBook(String ISBN, Patron patron) {
        Book book = books.get(ISBN);
        if (book == null) {
            logger.warning("Book not found: " + ISBN);
            return false;
        }
        if (borrowedBooks.contains(ISBN)) {
            reservationQueue.putIfAbsent(ISBN, new LinkedList<>());
            reservationQueue.get(ISBN).add(patron);
            logger.info("Book is already borrowed. Patron " + patron.getName() + " is added to the reservation queue.");
            return false;
        }
        borrowedBooks.add(ISBN);
        patron.borrowBook(ISBN);
        logger.info("Book checked out: " + book + " by patron " + patron.getName());
        return true;
    }

    public boolean returnBook(String ISBN, Patron patron) {
        if (!borrowedBooks.contains(ISBN)) {
            logger.warning("Book is not borrowed: " + ISBN);
            return false;
        }
        borrowedBooks.remove(ISBN);
        logger.info("Book returned: " + books.get(ISBN) + " by patron " + patron.getName());

        Queue<Patron> queue = reservationQueue.get(ISBN);
        if (queue != null && !queue.isEmpty()) {
            Patron nextPatron = queue.poll();
            notificationService.notify(nextPatron, books.get(ISBN));
            logger.info("Notified patron " + nextPatron.getName() + " about book availability.");
            if (queue.isEmpty()) {
                reservationQueue.remove(ISBN);
            }
        }
        return true;
    }

    public boolean transferBook(String ISBN, Branch toBranch) {
        if (!books.containsKey(ISBN)) {
            logger.warning("Book not found for transfer: " + ISBN);
            return false;
        }
        Book book = books.get(ISBN);
        removeBook(ISBN);
        toBranch.addBook(book);
        logger.info("Transferred book " + book + " from " + name + " to " + toBranch.getName());
        return true;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public boolean isAvailable(String ISBN) {
        return books.containsKey(ISBN) && !borrowedBooks.contains(ISBN);
    }
}
