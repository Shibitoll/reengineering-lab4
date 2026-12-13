package edu.sumdu.rentals;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VideoGameRentalTest {
    @Test
    void ps3FiveDaysWithoutConsoleCostsFivePointTwentyFive() {
        VideoGameRental rental = new VideoGameRental(new Ps3Game("Little Big Planet"), 5, false);
        assertEquals(5.25, rental.getCharge(), 1e-9);
        assertEquals(2, rental.getFrequentRenterPoints());
    }

    @Test
    void wiiFiveDaysWithConsoleAddsFeeAndBonus() {
        VideoGameRental rental = new VideoGameRental(new WiiGame("Family game"), 5, true);
        assertEquals(40.24, rental.getCharge(), 1e-9);
        assertEquals(6, rental.getFrequentRenterPoints());
    }

    @Test
    void ps3FourDaysWithConsoleAtBoundaryCostsThirtySevenPointNinetyNine() {
        VideoGameRental rental = new VideoGameRental(new Ps3Game("God of War"), 4, true);
        assertEquals(37.99, rental.getCharge(), 1e-9);
        assertEquals(2, rental.getFrequentRenterPoints());
    }

    @Test
    void xboxThreeDaysWithoutConsoleAtBoundaryCostsThreePointFive() {
        VideoGameRental rental = new VideoGameRental(new Xbox360Game("Halo 3"), 3, false);
        assertEquals(3.5, rental.getCharge(), 1e-9);
        assertEquals(2, rental.getFrequentRenterPoints());
    }

    @Test
    void xboxFourDaysWithConsoleAddsExtraDayAndBonusPoint() {
        VideoGameRental rental = new VideoGameRental(new Xbox360Game("Gears of War"), 4, true);
        assertEquals(38.99, rental.getCharge(), 1e-9);
        assertEquals(3, rental.getFrequentRenterPoints());
    }

    @Test
    void wiiFourDaysWithoutConsoleAtBoundaryCostsThree() {
        VideoGameRental rental = new VideoGameRental(new WiiGame("Mario Kart"), 4, false);
        assertEquals(3.0, rental.getCharge(), 1e-9);
        assertEquals(1, rental.getFrequentRenterPoints());
    }
}