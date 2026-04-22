package appel.free;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/java-ai")
public class JavaAiResource {

    @Inject
    JavaAiService aiService;

    @GET
    @Path("/cool-fact")
    @Produces(MediaType.TEXT_PLAIN)
    public String getCoolFact() {
        return aiService.getRandomJavaFact();
    }
}
