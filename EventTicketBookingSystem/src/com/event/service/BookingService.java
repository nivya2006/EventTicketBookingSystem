package com.event.service;
import java.util.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import com.event.bean.Booking;
import com.event.bean.Event;
import com.event.dao.EventDAO;
import com.event.dao.BookingDAO;
import com.event.util.ActiveBookingException;
import com.event.util.EventSoldOutException;
import com.event.util.ValidationException;

public class BookingService {
	EventDAO EventDAO=new EventDAO();
	BookingDAO BookingDAO=new BookingDAO();
	public Event viewEventDetails(String eventID) throws ValidationException {
		if(eventID !=null && !eventID.isBlank()) {
		    Event event=EventDAO.findEvent(eventID);
		    return event;
		}
		else {
			throw new ValidationException("Invalid EventID!!EventID cannot be blank");
		}
	}
	public boolean addNewEvent(Event event) throws ValidationException {
		if(event.getEventID() ==null || event.getEventID().isBlank()) {
			throw new ValidationException("Invalid EventID!!EventID cannot be blank");
		}
		else if(event.getVenue() ==null || event.getVenue().isBlank()) {
			throw new ValidationException("Invalid Venue!!Venue cannot be blank");
		}
		else if(event.getTotalSeats()<0) {
			throw new ValidationException("TotalSeats must be positive");
		}
		else {
			String pattern="yyyy-mm-dd";
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
			 try {
		            LocalDate.parse((CharSequence) event.getEventDate(), formatter);
		        } catch (DateTimeParseException e) {
		        	throw new ValidationException("EventDate must be in 'YYYY-MM-DD' format");
		        }
			 List<Event> list=EventDAO.viewAllEvents();
			 for(Event e:list) {
				 if(e.getEventID().equals(event.getEventID())) {
					 throw new ValidationException("EventID already exists!!!EventID must be unique");
				 }
			 }
			 EventDAO.insertEvent(event);
			 return true;
		}
	}
	public boolean removeEvent(String eventID) throws ValidationException, ActiveBookingException {
		if(eventID==null || eventID.isBlank()) {
			throw new ValidationException("Invalid EventID!!EventID cannot be blank");
		}
		else {
			List<Booking> list=BookingDAO.viewAllBooking();
			 for(Booking b:list) {
				 if(b.getEventID().equals(eventID)) {
					 throw new ActiveBookingException("EventID has active booking!!");
				 }
			 }
			 EventDAO.deleteEvent(eventID);
			 return true;
		}
	}
	public boolean bookTicket(String eventID,String customerName,int ticketsRequested) throws ValidationException, EventSoldOutException {
		if(eventID == null || eventID.isBlank()) {
			throw new ValidationException("Invalid EventID!!EventID cannot be blank");
		}
		else if(customerName == null || customerName.isBlank()) {
			throw new ValidationException("Invalid CustomerName!!CustomerName cannot be blank");
		}
		else if(ticketsRequested<0) {
			throw new ValidationException("TicketsRequested must be positive");
		}
	     Event event=EventDAO.findEvent(eventID);
	     if(event==null)
	    	 return false;
	     if(ticketsRequested > event.getAvailableSeats())
	    	 throw new EventSoldOutException("Insufficient Seats!!Requested seats exceeds Available seats");
	     int newAvailable = event.getAvailableSeats() - ticketsRequested;
	     EventDAO.updateAvailableSeats(eventID, newAvailable);
	     int bookingID=BookingDAO.generateBookingID();
	     Date date=Date.valueOf(LocalDate.now());
	     Booking booking = new Booking(bookingID,eventID,customerName,ticketsRequested,date);
	     boolean success=BookingDAO.recordBooking(booking);
	     if(success!=true) {
	    	 newAvailable = event.getAvailableSeats() + ticketsRequested;
		     EventDAO.updateAvailableSeats(eventID, newAvailable);
		     return false;
	     }
	     return true;
	}
	public boolean cancelBooking(int bookingID) throws ValidationException {
		if(bookingID < 0)
			throw new ValidationException("Invalid BookingID!!BookingID must be positive");
		Booking booking=null;
		List<Booking> list=BookingDAO.viewAllBooking();
		for(Booking b:list)
			if(b.getBookingID()==bookingID) {
				booking=b;
				break;
			}
		if(booking==null)
			return false;
		List<Event> li=EventDAO.viewAllEvents();
		Event event=null;
		for(Event e:li)
			if(booking.getEventID().equals(e.getEventID())){
				event=e;
				break;
			}
		if(event==null) return false;
		int newAvailable = event.getAvailableSeats() +booking.getTicketsBooked();
		EventDAO.updateAvailableSeats(event.getEventID(), newAvailable);
		boolean success=BookingDAO.removeBooking(bookingID);
		if(success!=true) {
	    	 newAvailable = event.getAvailableSeats()- booking.getTicketsBooked();
		     EventDAO.updateAvailableSeats(event.getEventID(), newAvailable);
		     return false;
	     }
	     return true;
	}
}
