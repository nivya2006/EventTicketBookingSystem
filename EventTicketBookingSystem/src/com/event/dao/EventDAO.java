package com.event.dao;
import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.event.bean.Event;
import com.event.util.DBUtil;

public class EventDAO {
	Connection con = DBUtil.getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
	public Event findEvent(String event_id) {
		Event ev = null;
		try {
			ps = con.prepareStatement("select * from EVENT_TBL where Event_id=?");
			ps.setString(1, event_id);
			rs = ps.executeQuery();
			if(rs.next())
			ev = new Event(rs.getString(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getInt(5),rs.getDate(6));

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ev;
	}
	public List<Event> viewAllEvents() {
		List<Event> list = new ArrayList<>();
		try {
			ps = con.prepareStatement("select * from EVENT_TBL");
			rs = ps.executeQuery();
			while (rs.next())
				list.add(new Event(rs.getString(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getInt(5),
						rs.getDate(6)));

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public boolean insertEvent(Event event) {
		try {
			ps = con.prepareStatement("INSERT INTO EVENT_TBL VALUES(?,?,?,?,?,?)");
			ps.setString(1, event.getEventID());
			ps.setString(2, event.getTitle());
			ps.setString(3, event.getVenue());
			ps.setInt(4, event.getTotalSeats());
			ps.setInt(5, event.getAvailableSeats());
			ps.setDate(6, event.getEventDate());
		    ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return true;
	}
	public boolean 	updateAvailableSeats(String eventID,int newCount) {
		try {
			ps = con.prepareStatement("UPDATE EVENT_TBL SET AVAILABLE_SEATS=? WHERE EVENT_ID=?");
			ps.setInt(1, newCount);
			ps.setString(2, eventID);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return true;
	}
	public boolean deleteEvent(String eventID) {
		try {
			ps = con.prepareStatement("DELETE FROM EVENT_TBL WHERE EVENT_ID=?");
			ps.setString(1, eventID);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return true;
	}

	
}