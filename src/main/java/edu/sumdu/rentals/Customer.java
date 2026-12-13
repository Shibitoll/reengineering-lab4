package edu.sumdu.rentals;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String name;
    private final List<MovieRental> movieRentals = new ArrayList<>();
    private final List<VideoGameRental> gameRentals = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addMovieRental(MovieRental rental) {
        movieRentals.add(rental);
    }

    public void addVideoGameRental(VideoGameRental rental) {
        gameRentals.add(rental);
    }

    public String statement() {
        double totalAmount = 0;
        int frequentRenterPoints = 0;
        StringBuilder result = new StringBuilder("Rental Record for " + name + "\n");

        for (MovieRental rental : movieRentals) {
            frequentRenterPoints += rental.getFrequentRenterPoints();
            result.append("\t")
                    .append(rental.getMovie().getTitle())
                    .append("\t")
                    .append(rental.getCharge())
                    .append("\n");
            totalAmount += rental.getCharge();
        }

        for (VideoGameRental rental : gameRentals) {
            frequentRenterPoints += rental.getFrequentRenterPoints();
            result.append("\t")
                    .append(rental.getVideoGame())
                    .append("\t")
                    .append(rental.getCharge())
                    .append("\n");
            totalAmount += rental.getCharge();
        }

        result.append("Amount owed is ").append(totalAmount).append("\n");
        result.append("You earned ").append(frequentRenterPoints).append(" frequent renter points");
        return result.toString();
    }
}