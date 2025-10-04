package com.ak.Service;

import com.ak.Config.DataBaseConfig;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class BookMyMovieSystem {

    Scanner sc = new Scanner(System.in);

    //Display Movies
    public void displayMovies()
    {
        try
        {
            Connection con = DataBaseConfig.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from movies");
            System.out.println("----------------Available Movies----------------");

            while (rs.next())
            {
                System.out.println(rs.getInt("movie_id")
                                            +". "+rs.getString("title")
                                            +" ("+rs.getString("genre")+")");
            }
        }
        catch (SQLException se)
        {
            se.printStackTrace();
        }
    }

    //Show Theaters In a City
    public void displayTheaters(String city)
    {
        try
        {
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select * from theaters where city = ?");

            stmt.setString(1,city);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Theaters in "+ city +" :");
            while (rs.next())
            {
                System.out.println(rs.getInt("theater_id")
                                +". "+rs.getString("name"));
            }

        }
        catch (SQLException se)
        {
            se.printStackTrace();
        }
    }

    //Display Show In A Theaters
    public boolean displayShows(int movieId, int theaterId)
    {
        try
        {
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select * from shows where movie_id = ? and theater_id = ?");

            stmt.setInt(1, movieId);
            stmt.setInt(2,theaterId);

            ResultSet rs = stmt.executeQuery();

            boolean found = false;

            //System.out.println("Available Shows");
            while (rs.next())
            {
                if (!found)
                {
                    System.out.println("Available Shows:");
                    found = true;
                }

                System.out.println(rs.getInt("show_id")
                        +". "+rs.getString("timing")
                        +" - Seats Available : "+rs.getInt("available_seats"));
            }

            if (!found)
            {
                System.out.println("Shows Not Available In Theater : " + theaterId);
                return false;
            }

        }
        catch (SQLException se)
        {
            se.printStackTrace();
        }
        return true;
    }

    //Book Ticket
    public void bookTickets(int userId, int showId, int theaterId, List<String> selectedSeats)
    {
        try
        {
            Connection con = DataBaseConfig.getConnection();
            con.setAutoCommit(false);

            //Check if seats are available
            boolean alreadyBookedSeats = false;
            for (String seat : selectedSeats)
            {
                PreparedStatement stmt = con.prepareStatement("select * from seat where seat_number = ? and show_id = ?");
                stmt.setString(1,seat);
                stmt.setInt(2,showId);
                ResultSet rs = stmt.executeQuery();

                if (rs.next() && rs.getBoolean("is_booked"))
                {
                    alreadyBookedSeats = true;
                    System.out.println("Seat "+seat+" Is Already Booked. Choose Another Seat");
                }

            }

            if (alreadyBookedSeats)
            {
                System.out.println("Booking Failed! Some Seats Are Already Booked.");
                con.rollback();
                return;
            }

            for (String seat : selectedSeats)
            {
                PreparedStatement stmt = con.prepareStatement("update seat set is_booked = true where seat_number = ? and show_id = ?");
                stmt.setString(1, seat);
                stmt.setInt(2, showId);
                stmt.executeUpdate();
            }

            double seatPrice = 200.0;
            double totalPrice = selectedSeats.size() * seatPrice;

            PreparedStatement stmt = con.prepareStatement(
                    "insert into bookings (user_id,show_id,seats_booked,total_price) values(?,?,?,?)");
            stmt.setInt(1,userId);
            stmt.setInt(2, showId);
            stmt.setString(3,String.join(",", selectedSeats));
            stmt.setDouble(4,totalPrice);

            stmt.executeUpdate();
            con.commit();

            int bookedSeats = checkHowManySeatsBooked(showId);
            System.out.println("Booked Seats Are : "+bookedSeats);
            updateAvailableSeats(showId, theaterId, bookedSeats);

            System.out.println("Booking Successful, Seats: "+selectedSeats+" | Total Price: "+totalPrice);

        }
        catch (SQLException se)
        {
            se.printStackTrace();
        }
    }

    //Check How Many Seats Are Booked In Single Show
    public int checkHowManySeatsBooked(int showId)
    {
        int bookedSeat = 0;
        try
        {
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select * from seat where is_booked = true and show_id = ?");
            stmt.setInt(1,showId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next())
            {
                bookedSeat++;
            }
        }
        catch (SQLException se)
        {
            se.printStackTrace();
        }
        return  bookedSeat;
    }


    // Update available seats in the show table
    public void updateAvailableSeats(int showId, int theaterId, int seatsToBook) {
        try
        {
            Connection con = DataBaseConfig.getConnection();
            con.setAutoCommit(false);

            PreparedStatement stmt = con.prepareStatement(
                    "update shows set available_seats = available_seats - ? where show_id = ? and theater_id = ?");

            stmt.setInt(1, seatsToBook);
            stmt.setInt(2, showId);
            stmt.setInt(3,theaterId);
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0)
            {
                System.out.println("Available seats updated successfully.");
            }
            else
            {
                System.out.println("Failed to update available seats.");
            }

            con.commit();
        }
        catch (SQLException se)
        {
            se.printStackTrace();
        }
    }

}
