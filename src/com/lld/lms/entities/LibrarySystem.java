package com.lld.lms.entities;
import java.util.*;
import java.util.logging.Logger;

public class LibrarySystem {

	private static final Logger logger = Logger.getLogger(LibrarySystem.class.getName());

    private Map<String, Branch> branches;
    private Map<String, Patron> patrons;
    private RecommendationStrategy recommendationStrategy;

    public LibrarySystem(RecommendationStrategy recommendationStrategy) {
        this.branches = new HashMap<>();
        this.patrons = new HashMap<>();
        this.recommendationStrategy = recommendationStrategy;
    }

    public void addBranch(Branch branch) {
        branches.put(branch.getName(), branch);
        logger.info("Branch added: " + branch.getName());
    }

    public Branch getBranch(String name) {
        return branches.get(name);
    }

    public void addPatron(Patron patron) {
        patrons.put(patron.getId(), patron);
        logger.info("Patron added: " + patron.getName());
    }

    public Patron getPatron(String id) {
        return patrons.get(id);
    }

    public List<Book> recommendBooks(String patronId) {
        Patron patron = patrons.get(patronId);
        if (patron != null) {
           // return recommendationStrategy.recommend(patron, branches);
        	return recommendationStrategy.recommend(patron, branches);
        }
        return new ArrayList<>();
    }
}
