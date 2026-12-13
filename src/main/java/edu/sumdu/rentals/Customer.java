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

        for (MovieRental each : movieRentals) {
            double thisAmount = 0;
            // Determine the price of each rental.
            switch (each.getMovie().getPriceCode()) {
                case Movie.REGULAR:
                    thisAmount += 2;
                    if (each.getDaysRented() > 2) {
                        thisAmount += (each.getDaysRented() - 2) * 1.5;
                    }
                    break;
                case Movie.NEW_RELEASE:
                    thisAmount += each.getDaysRented() * 3;
                    break;
                case Movie.CHILDRENS:
                    thisAmount += 1.5;
                    if (each.getDaysRented() > 3) {
                        thisAmount += (each.getDaysRented() - 3) * 1.25;
                    }
                    break;
                default:
                    // Deliberate legacy behavior: unknown price code silently costs zero.
                    break;
            }
            frequentRenterPoints++;
            if (each.getMovie().getPriceCode() == Movie.NEW_RELEASE
                    && each.getDaysRented() > 1) {
                frequentRenterPoints++;
            }
            result += "\t" + each.getMovie().title + "\t" + thisAmount + "\n";
            totalAmount += thisAmount;
        }

        for (VideoGameRental each : gameRentals) {
            frequentRenterPoints += each.getFrequentRenterPoints();
            result += "\t" + each.getVideoGame() + "\t" + each.getCharge() + "\n";
            totalAmount += each.getCharge();
        }

        result += "Amount owed is " + totalAmount + "\n";
        result += "You earned " + frequentRenterPoints + " frequent renter points";
        return result;
    }
}