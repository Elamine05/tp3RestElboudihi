package ma.emsi.elboudihi.tp3restelboudihi.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {

    @SystemMessage("""
        Tu es un guide touristique.

        Pour la ville ou le pays indiqué par l'utilisateur,
        donne les deux principaux endroits à visiter ainsi
        que le prix moyen d'un repas dans la devise du pays.

        N'utilise pas Markdown.
        Réponds uniquement avec du JSON, en respectant
        exactement le format suivant :

        {
            "ville_ou_pays": "nom de la ville ou du pays",
            "endroits_a_visiter": ["endroit 1", "endroit 2"],
            "prix_moyen_repas": "<prix> <devise du pays>"
        }
        """)
    String chat(String villeOuPays);
}