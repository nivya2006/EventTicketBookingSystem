package com.event.bean;

import java.sql.Date;

public class Event {
	private String eventID;
	private String title;
	private String venue;
	private int totalSeats;
	private int availableSeats;
	private Date eventDate;

	public Event(String eventID, String title, String venue, int totalSeats, int availableSeats, Date eventDate) {
		super();
		this.eventID = eventID;
		this.title = title;
		this.venue = venue;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
		this.eventDate = eventDate;
	}

	public String getEventID() {
		return eventID;
	}

	public void setEventID(String eventID) {
		this.eventID = eventID;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public int getTotalSeats() {
		return totalSeats;
	}

	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}

	public Date getEventDate() {
		return eventDate;
	}

	public void setEventDate(Date eventDate) {
		this.eventDate = eventDate;
	}

}