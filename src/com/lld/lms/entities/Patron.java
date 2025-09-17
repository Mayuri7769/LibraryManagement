package com.lld.lms.entities;
import java.util.HashMap;
import java.util.Map;

public class Patron {

	private String name;
    private String id;
    private Map<String, Integer> borrowingHistory;

    public Patron(String name, String id) {
        this.name = name;
        this.id = id;
        this.borrowingHistory = new HashMap<>();
    }

    public String getName() { 
    	return name; 
    	}
    public String getId() {
    	return id; 
    	}
    public Map<String, Integer> getBorrowingHistory() { 
    	return borrowingHistory; 
    	}

    public void updateInfo(String name) { 
    	this.name = name; 
    	}

    public void borrowBook(String ISBN) {
        borrowingHistory.put(ISBN, borrowingHistory.getOrDefault(ISBN, 0) + 1);
    }

    @Override
    public String toString() {
        return "Patron{" + "name='" + name + '\'' + ", id='" + id + '\'' + '}';
    }
}
