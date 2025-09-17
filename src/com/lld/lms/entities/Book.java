package com.lld.lms.entities;

public class Book {

	 private String title;
	    private String author;
	    private String ISBN;
	    private int publicationYear;

	    public Book(String title, String author, String ISBN, int publicationYear) {
	        this.title = title;
	        this.author = author;
	        this.ISBN = ISBN;
	        this.publicationYear = publicationYear;
	    }

	    public String getTitle() { 
	    	return title;
	    	}
	    public String getAuthor() { 
	    	return author;
	    	}
	    public String getISBN() { 
	    	return ISBN;
	    	}
	    public int getPublicationYear() { 
	    	return publicationYear;
	    	}

	    public void setTitle(String title) { 
	    	this.title = title; 
	    	}
	    public void setAuthor(String author) { 
	    	this.author = author; 
	    	}
	    public void setPublicationYear(int publicationYear) { 
	    	this.publicationYear = publicationYear; 
	    	}

	    @Override
	    public String toString() {
	        return "Book{" + "title='" + title + '\'' +
	                ", author='" + author + '\'' +
	                ", ISBN='" + ISBN + '\'' +
	                ", year=" + publicationYear +
	                '}';
	    }
}
