package com.ak.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BookMyMovieApp {

    public static void main(String[] args) {

        BookMyMovieSystem mbs = new BookMyMovieSystem();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter City");
        String city = sc.next();
        mbs.displayTheaters(city);

        System.out.println("Enter Theater ID and Movie ID :");
        int theaterId = sc.nextInt();
        int movieId = sc.nextInt();
        boolean b = mbs.displayShows(movieId, theaterId);
        if (!b)
        {
            return;
        }

        System.out.println("Enter User ID, Show ID, Theater ID And Number Of Seats");
        int userId = sc.nextInt();
        int showID = sc.nextInt();
        int theaterID = sc.nextInt();
        System.out.println("Enter Seat Number 1");
        String seat1 = sc.next();
        System.out.println("Enter Seat Number 2");
        String seat2 = sc.next();
        List<String> ss = new ArrayList<>();
        ss.add(seat1);
        ss.add(seat2);
        mbs.bookTickets(userId, showID, theaterID, ss);


    }
}
