package edu.sumdu.rentals;

import java.util.Vector;

/** Legacy code kept intentionally imperfect for safe-refactoring practice. */
public class Customer {
    public String name;
    private final Vector<MovieRental> movieRentals = new Vector<>();
    private final Vector<VideoGameRental> gameRentals = new Vector<>();

    public Customer(String name) {
        this.name = name;
    }

    public void addMovieRental(MovieRental rental) {
        movieRentals.addElement(rental);
    }

    public void addVideoGameRental(VideoGameRental rental) {
        gameRentals.addElement(rental);
    }

    public String statement() {
        double totalAmount = 0;
        int frequentRenterPoints = 0;
        String result = "Rental Record for " + name + "\n";

        for (MovieRental rental : movieRentals) {
            double thisAmount = rental.getCharge();
            frequentRenterPoints++;
            if (rental.getMovie().getPriceCode() == Movie.NEW_RELEASE
                    && rental.getDaysRented() > 1) {
                frequentRenterPoints++;
            }
            result += "\t" + rental.getMovie().title + "\t" + thisAmount + "\n";
            totalAmount += thisAmount;
        }

        for (VideoGameRental rental : gameRentals) {
            frequentRenterPoints += rental.getFrequentRenterPoints();
            result += "\t" + rental.getVideoGame() + "\t" + rental.getCharge() + "\n";
            totalAmount += rental.getCharge();
        }

        result += "Amount owed is " + totalAmount + "\n";
        result += "You earned " + frequentRenterPoints + " frequent renter points";
        return result;
    }
}