package com.lld.lms.entities;
import java.util.*;
import java.util.stream.Collectors;

public class FrequencyRecommendationStrategy implements RecommendationStrategy{

/*	@Override
	public List<Book> recommend(Patron patron, List<Book> allBooks) {
		// TODO Auto-generated method stub
		return null;
	}
*/
	
	@Override
	public List<Book> recommend(Patron patron, Map<String, Branch> branches) {
		// TODO Auto-generated method stub
		return null;
	}

	
	@Override
    public List<Book> recommend(Patron patron, List<Book> allBooks) {
        Map<String, Integer> history = patron.getBorrowingHistory();

        return allBooks.stream()
                .filter(book -> !history.containsKey(book.getISBN()))
                .sorted((b1, b2) -> {
                    int freq1 = history.getOrDefault(b1.getISBN(), 0);
                    int freq2 = history.getOrDefault(b2.getISBN(), 0);
                    return Integer.compare(freq2, freq1);
                })
                .limit(5)
                .collect(Collectors.toList());
    }  
}
