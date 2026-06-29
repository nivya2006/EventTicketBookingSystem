package com.event.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.event.bean.Booking;
import com.event.util.DBUtil;

public class BookingDAO {
	static int Id=70002;
	Connection con = DBUtil.getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
	public List<Booking> viewAllBooking() {
		List<Booking> list = new ArrayList<>();
		try {
			ps = con.prepareStatement("select * from BOOKING_TBL");
			rs = ps.executeQuery();
			while (rs.next())
				list.add(new Booking(rs.getInt(1),rs.getString(2), rs.getString(3), rs.getInt(4),rs.getDate(5)));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public int generateBookingID() {
		 int Id = 0;
		    try {
		        ps = con.prepareStatement("SELECT booking_seq.NEXTVAL FROM DUAL");
		        rs = ps.executeQuery();
		        if(rs.next()){
		        Id = rs.getInt(1);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return Id;
		  
	}
	public boolean recordBooking(Booking booking) {
		try {
			ps = con.prepareStatement("INSERT INTO BOOKING_TBL VALUES(?,?,?,?,?)");
			ps.setInt(1,booking.getBookingID());
			ps.setString(2,booking.getEventID());
			ps.setString(3,booking.getCustomerName());
			ps.setInt(4,booking.getTicketsBooked());			
			ps.setDate(5,booking.getBookingDate());
		    ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	public boolean removeBooking(int bookingID) {
		try {
			ps = con.prepareStatement("DELETE FROM BOOKING_TBL WHERE BOOKING_ID=?");
			ps.setInt(1, bookingID);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

}
