# BookTrainWebServiceRest

A JAX-RS REST service for searching trains and booking places.
Data is kept in memory, so reservations are lost on every redeployment.

## Requirements

- NetBeans (Java Web / Ant project)
- GlassFish v3 (Java EE 6, JAX-RS 1.1), running on JDK 8
- The NetBeans library "GlassFish Server JAX-RS", created when the server is registered

GlassFish 3.0 does not start on Java 8 until this line is added at the end of
`glassfish/osgi/felix/conf/config.properties`:

```
jre-1.8=${jre-1.7}
```

## Build and deploy

1. Start the server: `asadmin start-domain domain1`
2. In NetBeans, choose **Clean and Build**. The WAR is copied to GlassFish's
   `autodeploy` folder by the `-post-dist` target in `build.xml`.

NetBeans 31 cannot deploy to GlassFish 3.0 with **Run**, so use Clean and Build.

## API

Base URL: `http://localhost:8080/BookTrainWebServiceRest/resources`

| Method | Path | Success | Description |
|---|---|---|---|
| GET | `/trains` | 200 | All trains |
| GET | `/trains/numTrain-{id}` | 200 | One train |
| GET | `/trains/search?departure=&arrival=&arrivalhour=` | 200 | Search, ignoring case; every criterion is optional |
| POST | `/trains/booktrains?numTrain=&numberPlaces=` | 201 | Book places, returns the reservation number as text |
| GET | `/trains/booktrains` | 200 | All reservations |
| GET | `/trains/booktrains/{bookNumber}` | 200 | One reservation |
| PUT | `/trains/booktrains/{bookNumber}?numberPlaces=` | 200 | Change the number of places |
| DELETE | `/trains/booktrains/{bookNumber}` | 204 | Cancel a reservation |

Errors: 400 for a missing or invalid value, 404 for an unknown train or reservation.
A non-numeric `numberPlaces` also returns 404 (JAX-RS default).
`arrivalhour` is compared with the train's `heureDepart`, for example `1420`.

## Example

```
curl -X POST "http://localhost:8080/BookTrainWebServiceRest/resources/trains/booktrains?numTrain=TR123&numberPlaces=2"
```
