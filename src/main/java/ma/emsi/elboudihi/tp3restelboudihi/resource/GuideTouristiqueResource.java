package ma.emsi.elboudihi.tp3restelboudihi.resource;

import ma.emsi.elboudihi.tp3restelboudihi.llm.LlmClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * Retourne les informations touristiques d'une ville
     * ou d'un pays à l'aide d'un LLM.
     *
     * @param villeOuPays nom de la ville ou du pays
     * @return réponse JSON contenant les informations touristiques
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response endroitsDeVisite(
            @PathParam("ville_ou_pays") String villeOuPays) {

        String reponseJson = llmClient.envoyer(villeOuPays);

        return Response.ok(reponseJson).build();
    }
}