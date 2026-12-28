package soa.jaxrslabs.booktrainwebservicerest;

import javax.xml.bind.annotation.XmlRootElement;

/** A reservation of a number of places on a train. */
@XmlRootElement(name = "bookTrain")
public class BookTrain {

    private int bookNumber;
    private Train currentTrain;
    private int numberPlaces;

    public BookTrain() {
        // required by JAXB
    }

    public BookTrain(int bookNumber, Train currentTrain, int numberPlaces) {
        this.bookNumber = bookNumber;
        this.currentTrain = currentTrain;
        this.numberPlaces = numberPlaces;
    }

    public int getBookNumber() {
        return bookNumber;
    }

    public void setBookNumber(int bookNumber) {
        this.bookNumber = bookNumber;
    }

    public Train getCurrentTrain() {
        return currentTrain;
    }

    public void setCurrentTrain(Train currentTrain) {
        this.currentTrain = currentTrain;
    }

    public int getNumberPlaces() {
        return numberPlaces;
    }

    public void setNumberPlaces(int numberPlaces) {
        this.numberPlaces = numberPlaces;
    }
}
