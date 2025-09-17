package com.lld.lms.entities;

public class Factory {
	
// Factory Pattern Implementation
	 public static Branch createBranch(String name, NotificationService notificationService) {
	        return new Branch(name, notificationService);
	    }

	    public static Patron createPatron(String name, String id) {
	        return new Patron(name, id);
	    }
}
