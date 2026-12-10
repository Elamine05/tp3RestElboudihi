package ma.emsi.elboudihi.tp3restelboudihi.llm;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface GuideTouristique {

    @SystemMessage("""
        Tu es un guide touristique.

        Donne les principaux endroits à visiter dans
        la ville ou le pays indiqué par l'utilisateur,
        ainsi que le prix moyen d'un repas dans la devise locale.

        Respecte exactement le nombre d'endroits demandé.

        N'utilise pas Markdown.
        Réponds uniquement avec du JSON, en respectant
        exactement le format suivant :

        {
            "ville_ou_pays": "nom de la ville ou du pays",
            "endroits_a_visiter": ["endroit 1", "endroit 2"],
            "prix_moyen_repas": "<prix> <devise du pays>"
        }
        """)
    @UserMessage("""
        Donne les {{nb}} principaux endroits à visiter
        dans {{lieu}}, ainsi que le prix moyen d'un repas.
        """)
    String chat(@V("lieu") String villeOuPays,
                @V("nb") int nb);
}