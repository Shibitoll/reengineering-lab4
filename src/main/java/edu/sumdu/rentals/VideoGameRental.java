package edu.sumdu.rentals;

/** This class intentionally uses Object and type tests: refactor them in Lab 4. */
public class VideoGameRental {
    private final Object videoGame;
    private final int daysRented;
    private final boolean consoleRented;

    public VideoGameRental(Object videoGame, int daysRented, boolean consoleRented) {
        if (!(videoGame instanceof Ps3Game)
                && !(videoGame instanceof Xbox360Game)
                && !(videoGame instanceof WiiGame)) {
            throw new IllegalArgumentException("Unsupported game type");
        }
        this.videoGame = videoGame;
        this.daysRented = daysRented;
        this.consoleRented = consoleRented;
    }

    public Object getVideoGame() {
        return videoGame;
    }

    public int getDaysRented() {
        return daysRented;
    }

    public double getCharge() {
        if (videoGame instanceof Ps3Game) {
            return ((Ps3Game) videoGame).getCharge(daysRented, consoleRented);
        }
        if (videoGame instanceof Xbox360Game) {
            return ((Xbox360Game) videoGame).getCharge(daysRented, consoleRented);
        }
        if (videoGame instanceof WiiGame) {
            return ((WiiGame) videoGame).getCharge(daysRented, consoleRented);
        }
        return 0;
    }

    public int getFrequentRenterPoints() {
        if (videoGame instanceof Ps3Game) {
            return ((Ps3Game) videoGame).getFrequentRenterPoints(daysRented, consoleRented);
        }
        if (videoGame instanceof Xbox360Game) {
            return ((Xbox360Game) videoGame).getFrequentRenterPoints(daysRented, consoleRented);
        }
        if (videoGame instanceof WiiGame) {
            return ((WiiGame) videoGame).getFrequentRenterPoints(daysRented, consoleRented);
        }
        return 0;
    }
}