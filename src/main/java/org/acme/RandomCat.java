package org.acme;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.response.ErrorResponse;
import org.acme.response.RandomCatResponse;
import org.acme.response.external.ExternalCatImageResponse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Path("/api/cats/random")
public class RandomCat {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response randomCat() {
        try (HttpClient client = HttpClient.newHttpClient()) { // try-with-resources pattern
            HttpRequest catReq = HttpRequest.newBuilder()
                    .uri(URI.create("https://cataas.com/cat?json=true"))
                    .GET()
                    .build();
            HttpResponse<String> catResp = client.send(catReq, HttpResponse.BodyHandlers.ofString());
            ObjectMapper mapper = new ObjectMapper();
            ExternalCatImageResponse externalResp = mapper.readValue(catResp.body(), ExternalCatImageResponse.class);
            return Response.ok(new RandomCatResponse(externalResp.url)).build();
        } catch (Exception e) {
            // We could probably cache old responses and use them if we're unable to reach cataas
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse("failed to get random image data, try again later"))
                    .build();
        }
    }

}
