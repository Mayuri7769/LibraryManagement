package com.lld.lms.entities;
import java.util.List;
import java.util.logging.Logger;

public class LibrarySystemApp {

	//Main Method Implementation
	private static final Logger logger = Logger.getLogger(LibrarySystemApp.class.getName());

    public static void main(String[] args) {
        // Initialize NotificationService and Recommendation Strategy
        NotificationService notificationService = new SimpleNotificationService();
        RecommendationStrategy recommendationStrategy = new FrequencyRecommendationStrategy();

        // Create the library system
        LibrarySystem librarySystem = new LibrarySystem(recommendationStrategy);

        // Create branches using Factory
        Branch central = Factory.createBranch("Central", notificationService);
        Branch westSide = Factory.createBranch("WestSide", notificationService);

        librarySystem.addBranch(central);
        librarySystem.addBranch(westSide);

        // Create patrons using Factory
        Patron alice = Factory.createPatron("Alice", "P1");
        Patron bob = Factory.createPatron("Bob", "P2");

        librarySystem.addPatron(alice);
        librarySystem.addPatron(bob);

        // Add books to central branch
        central.addBook(new Book("Java Programming", "John Doe", "ISBN001", 2020));
        central.addBook(new Book("Design Patterns", "Erich Gamma", "ISBN002", 1994));
        central.addBook(new Book("Effective Java", "Joshua Bloch", "ISBN003", 2018));

        // Checkout books
        central.checkoutBook("ISBN001", alice); // Alice borrows "Java Programming"
        central.checkoutBook("ISBN002", bob);   // Bob borrows "Design Patterns"

        // Search books
        List<Book> searchResults = central.searchByAuthor("John");
        logger.info("Search by author 'John': " + searchResults);

        // Return book
        central.returnBook("ISBN001", alice);

        // Transfer book from central to west side branch
        central.transferBook("ISBN003", westSide);

        // Recommend books to Alice
        List<Book> recommendations = recommendationStrategy.recommend(alice, central.getAllBooks());
        logger.info("Recommendations for Alice: " + recommendations);

        // Show that notifications are working by reserving a book that's already borrowed
        central.checkoutBook("ISBN002", alice); // Book already borrowed by Bob
        central.returnBook("ISBN002", bob);     // Upon return, Alice should be notified
    }

}
