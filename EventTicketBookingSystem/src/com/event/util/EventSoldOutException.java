package com.event.util;

public class EventSoldOutException extends Exception {
	private String message;

	public EventSoldOutException(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "EventSoldOutException:" + message;
	}
}