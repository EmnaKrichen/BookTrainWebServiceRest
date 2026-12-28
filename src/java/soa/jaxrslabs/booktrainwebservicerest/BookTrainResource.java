package soa.jaxrslabs.booktrainwebservicerest;

import java.net.URI;
import java.util.List;
import javax.ws.rs.DELETE;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

/**
 * Reservations. Sub-resource reached through TrainResource, so it has no
 * class-level @Path of its own.
 *
 * Base: http://localhost:8080/BookTrainWebServiceRest/resources/trains/booktrains
 *
 *   POST   /?numTrain=&numberPlaces=   create, returns the reservation number
 *   GET    /                           all reservations
 *   GET    /{bookNumber}               one reservation
 *   PUT    /{bookNumber}?numberPlaces= change the number of places
 *   DELETE /{bookNumber}               cancel a reservation
 */
public class BookTrainResource {

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public Response createBookTrain(@QueryParam("numTrain") String numTrain,
                                    @QueryParam("numberPlaces") @DefaultValue("0") int numberPlaces,
                                    @Context UriInfo uriInfo) {
        if (numTrain == null || numberPlaces < 1) {
            throw error(Response.Status.BAD_REQUEST,
                    "numTrain and numberPlaces (at least 1) are required");
        }
        Train train = BookTrainBD.findTrain(numTrain);
        if (train == null) {
            throw error(Response.Status.NOT_FOUND, "Unknown train: " + numTrain);
        }
        String number = String.valueOf(BookTrainBD.addBookTrain(train, numberPlaces).getBookNumber());
        URI uri = uriInfo.getAbsolutePathBuilder().path(number).build();
        return Response.created(uri).entity(number).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<BookTrain> getBookTrains() {
        return BookTrainBD.getBookTrains();
    }

    @GET
    @Path("{bookNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    public BookTrain getBookTrain(@PathParam("bookNumber") int bookNumber) {
        return find(bookNumber);
    }

    @PUT
    @Path("{bookNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    public BookTrain updateBookTrain(@PathParam("bookNumber") int bookNumber,
                                     @QueryParam("numberPlaces") @DefaultValue("0") int numberPlaces) {
        if (numberPlaces < 1) {
            throw error(Response.Status.BAD_REQUEST, "numberPlaces (at least 1) is required");
        }
        BookTrain bookTrain = find(bookNumber);
        bookTrain.setNumberPlaces(numberPlaces);
        return bookTrain;
    }

    @DELETE
    @Path("{bookNumber}")
    public void removeBookTrain(@PathParam("bookNumber") int bookNumber) {
        BookTrainBD.getBookTrains().remove(find(bookNumber));
    }

    private static BookTrain find(int bookNumber) {
        BookTrain bookTrain = BookTrainBD.findBookTrain(bookNumber);
        if (bookTrain == null) {
            throw error(Response.Status.NOT_FOUND, "Unknown reservation: " + bookNumber);
        }
        return bookTrain;
    }

    private static WebApplicationException error(Response.Status status, String message) {
        return new WebApplicationException(Response.status(status)
                .type(MediaType.TEXT_PLAIN).entity(message).build());
    }
}
