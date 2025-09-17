package com.lld.lms.entities;
import java.util.List;
import java.util.Map;

public interface RecommendationStrategy {

	 List<Book> recommend(Patron patron, List<Book> allBooks);
	//List<Book> recommend(Patron patron, Map<String, Branch> branches);
	 
	 List<Book> recommend(Patron patron, Map<String, Branch> branches);
	 
	// original
	// List<Book> recommend(Patron patron, List<Book> allBooks);
}
