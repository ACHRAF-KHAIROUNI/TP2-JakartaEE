/*package ma.emsi.khairouni;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;
import io.github.cdimascio.dotenv.Dotenv;

import java.time.Duration;

public class Test4Embeddings {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();
        String cle = dotenv.get("GEMINI_API_KEY");
        String modelename =  dotenv.get("MODELai");

        // Modèle d'embeddings intégré
        EmbeddingModel modeleLocal =
                new BgeSmallEnV15EmbeddingModel();

        // Modèle d'embeddings externe Google
        EmbeddingModel modeleGoogle =
                GoogleGenAiEmbeddingModel.builder()
                        .apiKey(cle)
                        .modelName("gemini-embedding-001")
                        .taskType(
                                GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY
                        )
                        .timeout(Duration.ofSeconds(10))
                        .build();

        String[][] phrases = {
                {
                        "Je suis le president du Club D innovation EMSI Rabat.",
                        "j ai cree plusieur projet innovant "
                },
                {
                        "J'aime la robotique.",
                        "Je déteste fusion 3D."
                },
                {
                        "Un sage ne revient pas sur sa parole.",
                        "Mon devoir est d'être un modèle pour la prochaine génération."
                },
                {
                        "Dans le monde shinobi, ce n'est pas la façon dont on vit qui compte, mais la façon dont on meurt. ",
                        "Le bonheur n'est pas quelque chose que les hommes doivent rechercher."
                },
                {
                        "Je sais ! Pourquoi ne pas parier que je vais mourir ? ",
                        "Tu perds toujours, après tout. Parie que je vais mourir, et grâce à ta légendaire malchance, je reviendrai en vie."
                },
                {
                        "Les hommes ont besoin des femmes, et vice versa, notamment pour se faire quitter.",
                        "C'est le lot de tous les hommes. Se faire rejeter rend un homme plus fort. "
                }
        };

        for (int i = 0; i < phrases.length; i++) {

            String phrase1 = phrases[i][0];
            String phrase2 = phrases[i][1];

            // Embeddings du modèle local
            Response<Embedding> reponse1 = modeleLocal.embed(phrase1);
            Response<Embedding> reponse2 = modeleLocal.embed(phrase2);

            Embedding emb1 = reponse1.content();
            Embedding emb2 = reponse2.content();

            double similariteLocale =
                    CosineSimilarity.between(emb1, emb2);

            // Embeddings du modèle Google
            Response<Embedding> reponseGoogle1 =
                    modeleGoogle.embed(phrase1);

            Response<Embedding> reponseGoogle2 =
                    modeleGoogle.embed(phrase2);

            Embedding embGoogle1 = reponseGoogle1.content();
            Embedding embGoogle2 = reponseGoogle2.content();

            double similariteGoogle =
                    CosineSimilarity.between(embGoogle1, embGoogle2);

            // Affichage des résultats
            System.out.println("Couple " + (i + 1));
            System.out.println("Phrase 1 : " + phrase1);
            System.out.println("Phrase 2 : " + phrase2);
            System.out.println("Similarité locale : " + similariteLocale);
            System.out.println("Similarité Google : " + similariteGoogle);
            System.out.println();
        }
    }
}*/