package soa.jaxrslabs.booktrainwebservicerest;

import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/** Activates JAX-RS under /resources and registers the resource classes. */
@ApplicationPath("resources")
public class ApplicationConfig extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<Class<?>>();
        resources.add(TrainResource.class);
        resources.add(BookTrainResource.class);
        return resources;
    }
}
