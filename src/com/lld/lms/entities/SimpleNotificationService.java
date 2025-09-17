package com.lld.lms.entities;
import java.util.logging.Logger;


public class SimpleNotificationService implements NotificationService{

	//Observer Implementation
	 private static final Logger logger = Logger.getLogger(SimpleNotificationService.class.getName());

	    @Override
	    public void notify(Patron patron, Book book) {
	        logger.info("Notification to " + patron.getName() + ": Book '" + book.getTitle() + "' is now available.");
	    }
}
