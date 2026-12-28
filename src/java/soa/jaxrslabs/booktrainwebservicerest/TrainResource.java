package soa.jaxrslabs.booktrainwebservicerest;

import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * Base: http://localhost:8080/BookTrainWebServiceRest/resources/trains
 *
 *   GET /                                          all trains
 *   GET /numTrain-{id}                             one train
 *   GET /search?departure=&arrival=&arrivalhour=   filtered trains
 *   /booktrains                                    see BookTrainResource
 */
@Path("trains")
public class TrainResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Train> getTrains() {
        return BookTrainBD.getTrains();
    }

    @GET
    @Path("numTrain-{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Train getTrain(@PathParam("id") String numTrain) {
        Train train = BookTrainBD.findTrain(numTrain);
        if (train == null) {
            throw new WebApplicationException(Response.status(Response.Status.NOT_FOUND)
                    .type(MediaType.TEXT_PLAIN).entity("Unknown train: " + numTrain).build());
        }
        return train;
    }

    /**
     * Every criterion is optional; a missing or empty one is not applied.
     * Train only stores a departure time, so arrivalhour is compared with
     * heureDepart (exact match, for example 1420).
     */
    @GET
    @Path("search")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Train> searchTrains(@QueryParam("departure") String departure,
                                    @QueryParam("arrival") String arrival,
                                    @QueryParam("arrivalhour") String arrivalHour) {
        Integer hour = parseHour(arrivalHour);
        List<Train> result = new ArrayList<Train>();
        for (Train train : BookTrainBD.getTrains()) {
            if (matches(departure, train.getVilleDepart())
                    && matches(arrival, train.getVilleArrivee())
                    && (hour == null || hour == train.getHeureDepart())) {
                result.add(train);
            }
        }
        return result;
    }

    /** Sub-resource locator: no HTTP method, BookTrainResource handles the request. */
    @Path("booktrains")
    public BookTrainResource getBookTrainResource() {
        return new BookTrainResource();
    }

    private static boolean matches(String criterion, String value) {
        return isEmpty(criterion) || criterion.trim().equalsIgnoreCase(value);
    }

    private static boolean isEmpty(String s) {
        return s == null || s.trim().length() == 0;
    }

    private static Integer parseHour(String hour) {
        if (isEmpty(hour)) {
            return null;
        }
        try {
            return Integer.valueOf(hour.trim());
        } catch (NumberFormatException e) {
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST)
                    .type(MediaType.TEXT_PLAIN)
                    .entity("arrivalhour must be a number such as 1420").build());
        }
    }
}
