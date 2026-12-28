package soa.jaxrslabs.booktrainwebservicerest;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * In-memory "database". The lists are static because a resource instance is
 * created per request, and thread-safe because requests run concurrently.
 * The data is lost when the application is redeployed.
 */
public class BookTrainBD {

    private static final List<Train> trains = new CopyOnWriteArrayList<Train>();
    private static final List<BookTrain> bookTrains = new CopyOnWriteArrayList<BookTrain>();
    private static final AtomicInteger nextBookNumber = new AtomicInteger(1);

    static {
        trains.add(new Train("TR123", "Poitiers", "Paris", 1250));
        trains.add(new Train("TR127", "Poitiers", "Paris", 1420));
        trains.add(new Train("TR129", "Poitiers", "Paris", 1710));
    }

    private BookTrainBD() {
    }

    public static List<Train> getTrains() {
        return trains;
    }

    public static List<BookTrain> getBookTrains() {
        return bookTrains;
    }

    /** Returns the train with this number, or null. */
    public static Train findTrain(String numTrain) {
        for (Train train : trains) {
            if (train.getNumTrain().equals(numTrain)) {
                return train;
            }
        }
        return null;
    }

    /** Returns the reservation with this number, or null. */
    public static BookTrain findBookTrain(int bookNumber) {
        for (BookTrain bookTrain : bookTrains) {
            if (bookTrain.getBookNumber() == bookNumber) {
                return bookTrain;
            }
        }
        return null;
    }

    /** Stores a new reservation and gives it a unique number. */
    public static BookTrain addBookTrain(Train train, int numberPlaces) {
        BookTrain bookTrain = new BookTrain(nextBookNumber.getAndIncrement(), train, numberPlaces);
        bookTrains.add(bookTrain);
        return bookTrain;
    }
}
